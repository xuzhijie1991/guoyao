package com.kingdee.eas.custom.client;

import java.io.File;

import javax.swing.filechooser.FileFilter;

public class ExcelFileFilter extends FileFilter {
	private String[] extension = null;
	private String description = null;

	public ExcelFileFilter(String[] extension, String description) {
		this.extension = extension;
		this.description = description;
	}

	public boolean accept(File f) {
		if (f.isDirectory()) {
			return true;
		}

		for (String ext : this.extension) {
			if (f.getName().toLowerCase().endsWith(ext)) {
				return true;
			}
		}
		return false;
	}

	public String getDescription() {
		return this.description;
	}
}

