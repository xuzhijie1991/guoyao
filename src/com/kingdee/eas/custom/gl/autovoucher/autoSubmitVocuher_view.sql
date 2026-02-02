


create view autoSubmitVocuher_view as
SELECT   TOP (100) PERCENT voucher.FID AS voucherId, voucher.fnumber, com.FNumber AS companyNum, peri.Fnumber AS periodNum, 
                CONCAT(CONVERT(varchar(100), config.FCreateTime, 20), ':',  u.FName_L2, ':', voucher.fnumber) AS uniqueKey
FROM      dbo.T_GL_Voucher AS voucher LEFT OUTER JOIN
                dbo.T_ORG_Company AS com ON voucher.FCompanyID = com.FID LEFT OUTER JOIN
                dbo.T_BD_Period AS peri ON voucher.FPeriodID = peri.FID INNER JOIN
                dbo.T_AUT_CreatorAutoSumitConfig AS config ON voucher.FCreatorID = config.FVoucherUserID
				and config.fdisable = 0
				left join t_pm_user u on config.FVoucherUserID = u.fid
WHERE   (voucher.FBizStatus = 0)
ORDER BY uniqueKey ASC;







create view manualSubmitVocuher_view as
SELECT   TOP (100) PERCENT voucher.FID AS voucherId, voucher.fnumber, com.FNumber AS companyNum, peri.Fnumber AS periodNum, 
CONCAT(config.FDescription, ':', CONVERT(varchar(100), config.FCreateTime, 20), ':',  u.fname_l2, ':', voucher.fnumber) AS uniqueKey,
voucher.FCreatorID voucherCreatorID
FROM  T_GL_Voucher AS voucher LEFT OUTER JOIN
T_ORG_Company AS com ON voucher.FCompanyID = com.FID LEFT OUTER JOIN
T_BD_Period AS peri ON voucher.FPeriodID = peri.FID 
left OUTER join T_AUT_CreatorAutoSumitConfig AS config ON voucher.FCreatorID = config.FVoucherUserID
left OUTER join t_pm_user u on config.FVoucherUserID = u.fid
WHERE (voucher.FBizStatus = 0)
