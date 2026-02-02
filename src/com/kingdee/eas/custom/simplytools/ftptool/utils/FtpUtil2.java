/*** Eclipse Class Decompiler plugin, copyright (c) 2012 Chao Chen (cnfree2000@hotmail.com) ***/
package com.kingdee.eas.custom.simplytools.ftptool.utils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.List;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.tika.io.IOUtils;

import shaded.com.google.common.io.Files;


public class FtpUtil2 {
	private FTPClient ftp;

	public boolean connectFtp(Ftp f) throws Exception {
		this.ftp = new FTPClient();
		boolean flag = false;

		if (f.getPort() == null)
			this.ftp.connect(f.getIpAddr(), 21);
		else {
			this.ftp.connect(f.getIpAddr(), f.getPort().intValue());
		}

		this.ftp.login(f.getUserName(), f.getPwd());

		this.ftp.setBufferSize(1024);
		this.ftp.setFileType(2);
		this.ftp.enterLocalPassiveMode();
		int reply = this.ftp.getReplyCode();

		int vnMkDirResult = this.ftp.mkd(f.getPath());
		boolean vbCWDResult = this.ftp.changeWorkingDirectory(f.getPath());

		if (!(FTPReply.isPositiveCompletion(reply))) {
			this.ftp.disconnect();
			return flag;
		}
		return vbCWDResult;
	}
	public void changeCharSet(Ftp f) throws Exception{
		try {
			this.ftp = new FTPClient();
			int vnPort = 21;
			if (f.getPort() != null)
				vnPort = f.getPort().intValue();
			this.ftp.connect(f.getIpAddr(), vnPort);
			boolean vbPasswordCorrect = this.ftp.login(f.getUserName(), f
					.getPwd());
			if (!(vbPasswordCorrect))
				throw new Exception("登录失败");
			this.ftp.setBufferSize(1024);
			this.ftp.setFileType(2);
			this.ftp.enterLocalPassiveMode();

//			int vnMkDirResult = this.ftp.mkd(f.getPath());
			boolean vbEnterDirectorySuccess = this.ftp
					.changeWorkingDirectory(f.getPath());
			if (!(vbEnterDirectorySuccess))
				throw new Exception("fail to enter path " + f.getPath());
			FTPFile[] files = ftp.listFiles(f.getPath());
			if (files == null) {
				throw new Exception(f.getPath() + "路径文件为空");
			}
			for (FTPFile file : files) {
				String oldName = file.getName();
				if (oldName.endsWith(".txt.txt")) {
					InputStream inputStream = this.ftp.retrieveFileStream(oldName);
					System.out.println("老名字:" + oldName);
					String newName = oldName.replace(".txt.txt", ".txt");
					newUpload(inputStream, oldName, newName);
				}
			}
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		} finally {
			closeFtp();
		}
	}
	
	public void rename(Ftp f) throws Exception{
		try {
			this.ftp = new FTPClient();
			int vnPort = 21;
			if (f.getPort() != null)
				vnPort = f.getPort().intValue();
			this.ftp.connect(f.getIpAddr(), vnPort);
			boolean vbPasswordCorrect = this.ftp.login(f.getUserName(), f
					.getPwd());
			if (!(vbPasswordCorrect))
				throw new Exception("登录失败");
			this.ftp.setBufferSize(1024);
			this.ftp.setFileType(2);
			this.ftp.enterLocalPassiveMode();

			boolean vbEnterDirectorySuccess = this.ftp
					.changeWorkingDirectory(f.getPath());
			if (!(vbEnterDirectorySuccess))
				throw new Exception("fail to enter path " + f.getPath());
			FTPFile[] files = ftp.listFiles(f.getPath());
			if (files == null) {
				throw new Exception(f.getPath() + "路径文件为空");
			}
			for (FTPFile file : files) {
				String oldName = file.getName();
				if (oldName.endsWith(".txt.txt")) {
					System.out.println("老名字:" + oldName);
					String newName = oldName.replace(".txt.txt", ".txt");
			    	System.out.println("新名字:" + newName);
					//如果是，则修改
					boolean isSuccess = ftp.rename(oldName, newName);
					if (!isSuccess) {
						System.out.println(file.getName() + "修改失败,请确认是否存在重名的文件");
					} 
				}
			}
		} catch (Exception e) {
			throw new Exception(e.getMessage());
		} finally {
			closeFtp();
		}
	}
	public void closeFtp() {
		if ((this.ftp == null) || (!(this.ftp.isConnected())))
			return;
		try {
			this.ftp.logout();
			this.ftp.disconnect();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void newUpload(InputStream is, String oldName, String newName) throws Exception{
		byte[] byteArray = IOUtils.toByteArray(new InputStreamReader(is, "UTF-8"), "GBK");
		is.close();
		this.ftp.completePendingCommand();
		System.out.println("deal " + oldName + " begin");
//		File file2 = new File(path + oldName);
//		List<String> list = Files.readLines(file2, Charset.forName("UTF-8"));
//		StringBuffer sb = new StringBuffer();
//		for (String line : list) {
//			sb.append(line).append("\n");
//		}
//		InputStream is = new ByteArrayInputStream(sb.toString().getBytes("GBK"));
		String filename = new String(newName.getBytes("GBK"),
				"iso-8859-1");
		System.out.println("upload new File:" + filename);
		boolean isSuccess = this.ftp.storeFile(filename, new ByteArrayInputStream(byteArray));
		if (isSuccess) {
			System.out.println("upload new File success");
			System.out.println("delete old file:" + oldName);
			isSuccess = this.ftp.deleteFile(oldName);
			if (isSuccess) {
				System.out.println("delete old file success");
			} else {
				System.out.println("delete old file fail");
			}
		} else {
			System.out.println("upload new file fail");
		}
		System.out.println("deal " + oldName + " end");
	}
	
	public void upload(File f) throws Exception {
		if (f.isDirectory()) {
			this.ftp.makeDirectory(f.getName());
			this.ftp.changeWorkingDirectory(f.getName());
			String[] files = f.list();
			for (String fstr : files) {
				File file1 = new File(f.getPath() + File.separatorChar + fstr);
				if (file1.isDirectory()) {
					upload(file1);
					this.ftp.changeToParentDirectory();
				} else {
					File file2 = new File(f.getPath() + File.separator + fstr);
					FileInputStream input = new FileInputStream(file2);
					String filename = new String(file2.getName()
							.getBytes("GBK"), "iso-8859-1");
					this.ftp.storeFile(filename, input);

					input.close();
					closeFtp();
				}
			}
		} else {
			File file2 = new File(f.getPath());
			FileInputStream input = new FileInputStream(file2);
			String filename = new String(file2.getName().getBytes("GBK"),
					"iso-8859-1");
			this.ftp.storeFile(filename, input);
			input.close();
			closeFtp();
		}
	}

	public void remove(File f) throws Exception {
		String filename = new String(f.getName().getBytes("GBK"), "iso-8859-1");
		this.ftp.deleteFile(filename);

		closeFtp();
	}

	public void upload(Ftp currentftp, File file) throws Exception {
		boolean isConnect = connectFtp(currentftp);
		if (isConnect)
			upload(file);
		else
			throw new Exception("FTP服务器连接失败");
	}

	public void remove(Ftp currentftp, File file) throws Exception {
		boolean isConnect = connectFtp(currentftp);
		if (isConnect)
			remove(file);
		else
			throw new Exception("FTP服务器连接失败");
	}

	public void testLocalConnect() throws Exception {
		Ftp ftp = new Ftp("192.168.1.100", "ftp", "Yushu12345", 43, "D:/ftp");
		FtpUtil2 FtpUtil = new FtpUtil2();
		File file = new File("D:/测试.xls");
		FtpUtil.upload(ftp, file);
		System.out.println("ok");
	}

	public String sEnterDirectory(String psDirPath) {
		String rsErrAt = "";
		try {
			rsErrAt = "making directory";
			this.ftp.makeDirectory(psDirPath);
			rsErrAt = "changing working directory";
			this.ftp.changeWorkingDirectory(psDirPath);
			rsErrAt = "";
		} catch (IOException e) {
			rsErrAt = rsErrAt + " error for " + e.getMessage();
		} finally {
			return rsErrAt;
		}
	}

	public String sUploadFileToDir(Ftp pftp, String psDirPath,
			File pfLocalFile, String psTargetFileName) {
		String rs = "";
		String rsErrAt = "";
		FileInputStream input = null;
		try {
			rsErrAt = "connecting";
			this.ftp = new FTPClient();
			boolean flag = false;
			int vnPort = 21;
			if (pftp.getPort() == null)
				vnPort = pftp.getPort().intValue();
			this.ftp.connect(pftp.getIpAddr(), 21);
			boolean vbPasswordCorrect = this.ftp.login(pftp.getUserName(), pftp
					.getPwd());
			if (!(vbPasswordCorrect))
				return " wrong password";
			this.ftp.setBufferSize(1024);
			this.ftp.setFileType(2);
			this.ftp.enterLocalPassiveMode();
			int reply = this.ftp.getReplyCode();

			int vnMkDirResult = this.ftp.mkd(psDirPath);
			boolean vbEnterDirectorySuccess = this.ftp
					.changeWorkingDirectory(psDirPath);
			if (!(vbEnterDirectorySuccess))
				return "fail to enter path " + psDirPath;
			input = new FileInputStream(pfLocalFile);
			String filename = new String(psTargetFileName.getBytes("GBK"),
					"iso-8859-1");
			this.ftp.storeFile(filename, input);
		} catch (Exception e) {
			rsErrAt = rsErrAt + " error for " + e.getMessage();
		} finally {
			if (input == null)
				try {
					input.close();
				} catch (IOException localIOException3) {
				}
			closeFtp();
		}
		return "";
	}
}