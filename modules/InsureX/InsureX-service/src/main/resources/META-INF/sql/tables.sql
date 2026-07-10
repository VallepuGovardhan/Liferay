create table INSUREX_Claim (
	uuid_ VARCHAR(75) null,
	claimId LONG not null primary key,
	userId LONG,
	userPolicyId LONG,
	claimNumber VARCHAR(75) null,
	claimAmount DOUBLE,
	submissionDate DATE null,
	status VARCHAR(75) null,
	remarks VARCHAR(75) null
);

create table INSUREX_CustomerProfile (
	uuid_ VARCHAR(75) null,
	profileId LONG not null primary key,
	companyId LONG,
	userId LONG,
	dateOfBirth DATE null,
	phoneNumber VARCHAR(75) null,
	kycStatus VARCHAR(75) null,
	riskCategory VARCHAR(75) null
);

create table INSUREX_PaymentHistory (
	uuid_ VARCHAR(75) null,
	paymentId LONG not null primary key,
	userId LONG,
	userPolicyId LONG,
	transactionId VARCHAR(75) null,
	amountPaid DOUBLE,
	paymentDate DATE null,
	paymentMethod VARCHAR(75) null,
	paymentStatus VARCHAR(75) null
);

create table INSUREX_PolicyMaster (
	uuid_ VARCHAR(75) null,
	policyMasterId LONG not null primary key,
	policyName VARCHAR(75) null,
	policyType VARCHAR(75) null,
	basePremium DOUBLE,
	coverageAmount DOUBLE,
	isActive BOOLEAN
);

create table INSUREX_UserPolicy (
	uuid_ VARCHAR(75) null,
	userPolicyId LONG not null primary key,
	userId LONG,
	policyMasterId LONG,
	policyNumber VARCHAR(75) null,
	startDate DATE null,
	endDate DATE null,
	customPremium DOUBLE,
	status VARCHAR(75) null
);