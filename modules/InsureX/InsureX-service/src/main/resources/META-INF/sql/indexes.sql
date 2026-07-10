create index IX_2BFBA067 on INSUREX_Claim (status[$COLUMN_LENGTH:75$]);
create index IX_CD7AB9BB on INSUREX_Claim (userId);
create index IX_BCF50F8D on INSUREX_Claim (userPolicyId);
create index IX_A7241413 on INSUREX_Claim (uuid_[$COLUMN_LENGTH:75$]);

create index IX_A6C4E147 on INSUREX_CustomerProfile (kycStatus[$COLUMN_LENGTH:75$]);
create index IX_CC8A5BEA on INSUREX_CustomerProfile (userId);
create index IX_758FF004 on INSUREX_CustomerProfile (uuid_[$COLUMN_LENGTH:75$]);

create index IX_4F88DD14 on INSUREX_PaymentHistory (transactionId[$COLUMN_LENGTH:75$]);
create index IX_BD9EDB61 on INSUREX_PaymentHistory (userPolicyId);
create index IX_E9732EBF on INSUREX_PaymentHistory (uuid_[$COLUMN_LENGTH:75$]);

create index IX_C1E2E49F on INSUREX_PolicyMaster (isActive);
create index IX_689B411B on INSUREX_PolicyMaster (policyType[$COLUMN_LENGTH:75$]);
create index IX_1FB282B9 on INSUREX_PolicyMaster (uuid_[$COLUMN_LENGTH:75$]);

create index IX_5C4D7293 on INSUREX_UserPolicy (policyNumber[$COLUMN_LENGTH:75$]);
create index IX_F52BE62A on INSUREX_UserPolicy (status[$COLUMN_LENGTH:75$]);
create index IX_96AAFF7E on INSUREX_UserPolicy (userId);
create index IX_31C289F0 on INSUREX_UserPolicy (uuid_[$COLUMN_LENGTH:75$]);