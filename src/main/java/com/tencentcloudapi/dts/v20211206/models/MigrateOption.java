/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.dts.v20211206.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MigrateOption extends AbstractModel {

    /**
    * <p>Migration object option, which specifies the database and table objects to be migrated by the migration service.</p>
    */
    @SerializedName("DatabaseTable")
    @Expose
    private DatabaseTableObject DatabaseTable;

    /**
    * <p>Migration type. Valid values: full (full migration), structure (structure migration), and fullAndIncrement (full and incremental migration). Default value: fullAndIncrement. Note that redis and keewidb only support the fullAndIncrement type.</p>
    */
    @SerializedName("MigrateType")
    @Expose
    private String MigrateType;

    /**
    * <p>Data consistency check option. By default, consistency check is disabled.</p>
    */
    @SerializedName("Consistency")
    @Expose
    private ConsistencyOption Consistency;

    /**
    * <p>Specifies whether to migrate accounts. Valid values: true (migrate accounts) and false (do not migrate accounts).</p>
    */
    @SerializedName("IsMigrateAccount")
    @Expose
    private Boolean IsMigrateAccount;

    /**
    * <p>Specifies whether to use the Root account of the source database to overwrite the target database. Valid values: false (do not overwrite) and true (overwrite). This parameter should be set to false when migrating selected databases or tables or performing structure migration. Note that this parameter is only valid for legacy migration.</p>
    */
    @SerializedName("IsOverrideRoot")
    @Expose
    private Boolean IsOverrideRoot;

    /**
    * <p>Specifies whether to set the target database to read-only during migration (only valid for mysql). Valid values: true (set to read-only) and false (do not set to read-only, default).</p>
    */
    @SerializedName("IsDstReadOnly")
    @Expose
    private Boolean IsDstReadOnly;

    /**
    * <p>Other additional information. Extra parameters can be set for specific databases.<br>For Redis, the following parameters can be defined:<br>[&quot;DstWriteMode&quot;:normal,     Target database write mode. Valid values: clearData (clear the data of the target instance), overwrite (execute the task in overwrite mode), and normal (require the target database to be empty; otherwise, the check fails). If not specified, the task is executed in overwrite mode by default.    &quot;IsDstReadOnly&quot;:true,     Specifies whether to set the target database to read-only during migration. Valid values: true (set to read-only) and false (do not set to read-only).     &quot;ClientOutputBufferHardLimit&quot;:512,     Hard capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferSoftLimit&quot;:512,     Soft capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferPersistTime&quot;:60, Duration of the soft limit of the replica buffer (seconds).     &quot;ReplBacklogSize&quot;:512,     Capacity limit of the ring buffer (MB).     &quot;ReplTimeout&quot;:120,        Replication timeout (seconds).     &quot;IsExpireKey&quot;:&quot;true&quot;, Automatically evicts expired keys.]</p><p>For Tidb, the following parameters can be defined:<br>[&quot;tidb_increment_enable&quot;:true,     Incremental migration switch. Valid values: true (enable incremental migration, and the platform extracts the user-created Kafka configuration from the following ticdc_kafka_* fields) and false or not passed (only perform structure and full migration, and ignore all ticdc_kafka_* fields). The value must strictly match the string true (case-insensitive) to enable incremental migration.    &quot;ticdc_kafka_broker&quot;:&quot;1.1.1.1:9092&quot;,     Kafka broker address for TiCDC output (user-created Kafka; the platform is not responsible for creating or reclaiming topics). Required when incremental migration is enabled.    &quot;ticdc_kafka_topic&quot;:&quot;tidb_topic&quot;,     Kafka topic for TiCDC output. Required when incremental migration is enabled (optional for connectivity test scenarios).    &quot;ticdc_kafka_data_format&quot;:&quot;open-protocol&quot;,     Data format. Valid values: open-protocol (default if not passed) and canal-json. Other values fail the check.    &quot;ticdc_kafka_security_protocol&quot;:&quot;PLAINTEXT&quot;,     Transport layer security protocol. Valid values: PLAINTEXT (default, no authentication, and the following authentication fields are ignored), SASL_PLAINTEXT, and SASL_SSL. Other values fail the check.    &quot;ticdc_kafka_sasl_mechanism&quot;:&quot;SCRAM-SHA-256&quot;,     SASL authentication mechanism. Valid values: SCRAM-SHA-256 and SCRAM-SHA-512. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_username&quot;:&quot;user&quot;,     Kafka SASL username. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_password&quot;:&quot;password&quot;,     Kafka SASL password. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL (not trimmed, leading and trailing spaces are allowed).    &quot;ticdc_kafka_ssl_ca_base64_content&quot;:&quot;base64 string&quot;,     Base64-encoded CA certificate content. Only used when security_protocol=SASL_SSL. Optional (empty means trusting the system root certificates).]</p>
    */
    @SerializedName("ExtraAttr")
    @Expose
    private KeyValuePairOption [] ExtraAttr;

    /**
    * <p>pgsql migration category. Valid values: logical (logical migration) and physical (physical migration).</p>
    */
    @SerializedName("MigrateWay")
    @Expose
    private String MigrateWay;

    /**
    * <p>Rate limiting parameters in the migration configuration phase.</p>
    */
    @SerializedName("RateLimit")
    @Expose
    private RateLimit RateLimit;

    /**
    * <p>DDL policy for skipping errors.</p>
    */
    @SerializedName("SkipDdlOnError")
    @Expose
    private SkipDdlOnError SkipDdlOnError;

    /**
    * <p>Account list.</p>
    */
    @SerializedName("AccountList")
    @Expose
    private AccountOption [] AccountList;

    /**
     * Get <p>Migration object option, which specifies the database and table objects to be migrated by the migration service.</p> 
     * @return DatabaseTable <p>Migration object option, which specifies the database and table objects to be migrated by the migration service.</p>
     */
    public DatabaseTableObject getDatabaseTable() {
        return this.DatabaseTable;
    }

    /**
     * Set <p>Migration object option, which specifies the database and table objects to be migrated by the migration service.</p>
     * @param DatabaseTable <p>Migration object option, which specifies the database and table objects to be migrated by the migration service.</p>
     */
    public void setDatabaseTable(DatabaseTableObject DatabaseTable) {
        this.DatabaseTable = DatabaseTable;
    }

    /**
     * Get <p>Migration type. Valid values: full (full migration), structure (structure migration), and fullAndIncrement (full and incremental migration). Default value: fullAndIncrement. Note that redis and keewidb only support the fullAndIncrement type.</p> 
     * @return MigrateType <p>Migration type. Valid values: full (full migration), structure (structure migration), and fullAndIncrement (full and incremental migration). Default value: fullAndIncrement. Note that redis and keewidb only support the fullAndIncrement type.</p>
     */
    public String getMigrateType() {
        return this.MigrateType;
    }

    /**
     * Set <p>Migration type. Valid values: full (full migration), structure (structure migration), and fullAndIncrement (full and incremental migration). Default value: fullAndIncrement. Note that redis and keewidb only support the fullAndIncrement type.</p>
     * @param MigrateType <p>Migration type. Valid values: full (full migration), structure (structure migration), and fullAndIncrement (full and incremental migration). Default value: fullAndIncrement. Note that redis and keewidb only support the fullAndIncrement type.</p>
     */
    public void setMigrateType(String MigrateType) {
        this.MigrateType = MigrateType;
    }

    /**
     * Get <p>Data consistency check option. By default, consistency check is disabled.</p> 
     * @return Consistency <p>Data consistency check option. By default, consistency check is disabled.</p>
     */
    public ConsistencyOption getConsistency() {
        return this.Consistency;
    }

    /**
     * Set <p>Data consistency check option. By default, consistency check is disabled.</p>
     * @param Consistency <p>Data consistency check option. By default, consistency check is disabled.</p>
     */
    public void setConsistency(ConsistencyOption Consistency) {
        this.Consistency = Consistency;
    }

    /**
     * Get <p>Specifies whether to migrate accounts. Valid values: true (migrate accounts) and false (do not migrate accounts).</p> 
     * @return IsMigrateAccount <p>Specifies whether to migrate accounts. Valid values: true (migrate accounts) and false (do not migrate accounts).</p>
     */
    public Boolean getIsMigrateAccount() {
        return this.IsMigrateAccount;
    }

    /**
     * Set <p>Specifies whether to migrate accounts. Valid values: true (migrate accounts) and false (do not migrate accounts).</p>
     * @param IsMigrateAccount <p>Specifies whether to migrate accounts. Valid values: true (migrate accounts) and false (do not migrate accounts).</p>
     */
    public void setIsMigrateAccount(Boolean IsMigrateAccount) {
        this.IsMigrateAccount = IsMigrateAccount;
    }

    /**
     * Get <p>Specifies whether to use the Root account of the source database to overwrite the target database. Valid values: false (do not overwrite) and true (overwrite). This parameter should be set to false when migrating selected databases or tables or performing structure migration. Note that this parameter is only valid for legacy migration.</p> 
     * @return IsOverrideRoot <p>Specifies whether to use the Root account of the source database to overwrite the target database. Valid values: false (do not overwrite) and true (overwrite). This parameter should be set to false when migrating selected databases or tables or performing structure migration. Note that this parameter is only valid for legacy migration.</p>
     */
    public Boolean getIsOverrideRoot() {
        return this.IsOverrideRoot;
    }

    /**
     * Set <p>Specifies whether to use the Root account of the source database to overwrite the target database. Valid values: false (do not overwrite) and true (overwrite). This parameter should be set to false when migrating selected databases or tables or performing structure migration. Note that this parameter is only valid for legacy migration.</p>
     * @param IsOverrideRoot <p>Specifies whether to use the Root account of the source database to overwrite the target database. Valid values: false (do not overwrite) and true (overwrite). This parameter should be set to false when migrating selected databases or tables or performing structure migration. Note that this parameter is only valid for legacy migration.</p>
     */
    public void setIsOverrideRoot(Boolean IsOverrideRoot) {
        this.IsOverrideRoot = IsOverrideRoot;
    }

    /**
     * Get <p>Specifies whether to set the target database to read-only during migration (only valid for mysql). Valid values: true (set to read-only) and false (do not set to read-only, default).</p> 
     * @return IsDstReadOnly <p>Specifies whether to set the target database to read-only during migration (only valid for mysql). Valid values: true (set to read-only) and false (do not set to read-only, default).</p>
     */
    public Boolean getIsDstReadOnly() {
        return this.IsDstReadOnly;
    }

    /**
     * Set <p>Specifies whether to set the target database to read-only during migration (only valid for mysql). Valid values: true (set to read-only) and false (do not set to read-only, default).</p>
     * @param IsDstReadOnly <p>Specifies whether to set the target database to read-only during migration (only valid for mysql). Valid values: true (set to read-only) and false (do not set to read-only, default).</p>
     */
    public void setIsDstReadOnly(Boolean IsDstReadOnly) {
        this.IsDstReadOnly = IsDstReadOnly;
    }

    /**
     * Get <p>Other additional information. Extra parameters can be set for specific databases.<br>For Redis, the following parameters can be defined:<br>[&quot;DstWriteMode&quot;:normal,     Target database write mode. Valid values: clearData (clear the data of the target instance), overwrite (execute the task in overwrite mode), and normal (require the target database to be empty; otherwise, the check fails). If not specified, the task is executed in overwrite mode by default.    &quot;IsDstReadOnly&quot;:true,     Specifies whether to set the target database to read-only during migration. Valid values: true (set to read-only) and false (do not set to read-only).     &quot;ClientOutputBufferHardLimit&quot;:512,     Hard capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferSoftLimit&quot;:512,     Soft capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferPersistTime&quot;:60, Duration of the soft limit of the replica buffer (seconds).     &quot;ReplBacklogSize&quot;:512,     Capacity limit of the ring buffer (MB).     &quot;ReplTimeout&quot;:120,        Replication timeout (seconds).     &quot;IsExpireKey&quot;:&quot;true&quot;, Automatically evicts expired keys.]</p><p>For Tidb, the following parameters can be defined:<br>[&quot;tidb_increment_enable&quot;:true,     Incremental migration switch. Valid values: true (enable incremental migration, and the platform extracts the user-created Kafka configuration from the following ticdc_kafka_* fields) and false or not passed (only perform structure and full migration, and ignore all ticdc_kafka_* fields). The value must strictly match the string true (case-insensitive) to enable incremental migration.    &quot;ticdc_kafka_broker&quot;:&quot;1.1.1.1:9092&quot;,     Kafka broker address for TiCDC output (user-created Kafka; the platform is not responsible for creating or reclaiming topics). Required when incremental migration is enabled.    &quot;ticdc_kafka_topic&quot;:&quot;tidb_topic&quot;,     Kafka topic for TiCDC output. Required when incremental migration is enabled (optional for connectivity test scenarios).    &quot;ticdc_kafka_data_format&quot;:&quot;open-protocol&quot;,     Data format. Valid values: open-protocol (default if not passed) and canal-json. Other values fail the check.    &quot;ticdc_kafka_security_protocol&quot;:&quot;PLAINTEXT&quot;,     Transport layer security protocol. Valid values: PLAINTEXT (default, no authentication, and the following authentication fields are ignored), SASL_PLAINTEXT, and SASL_SSL. Other values fail the check.    &quot;ticdc_kafka_sasl_mechanism&quot;:&quot;SCRAM-SHA-256&quot;,     SASL authentication mechanism. Valid values: SCRAM-SHA-256 and SCRAM-SHA-512. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_username&quot;:&quot;user&quot;,     Kafka SASL username. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_password&quot;:&quot;password&quot;,     Kafka SASL password. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL (not trimmed, leading and trailing spaces are allowed).    &quot;ticdc_kafka_ssl_ca_base64_content&quot;:&quot;base64 string&quot;,     Base64-encoded CA certificate content. Only used when security_protocol=SASL_SSL. Optional (empty means trusting the system root certificates).]</p> 
     * @return ExtraAttr <p>Other additional information. Extra parameters can be set for specific databases.<br>For Redis, the following parameters can be defined:<br>[&quot;DstWriteMode&quot;:normal,     Target database write mode. Valid values: clearData (clear the data of the target instance), overwrite (execute the task in overwrite mode), and normal (require the target database to be empty; otherwise, the check fails). If not specified, the task is executed in overwrite mode by default.    &quot;IsDstReadOnly&quot;:true,     Specifies whether to set the target database to read-only during migration. Valid values: true (set to read-only) and false (do not set to read-only).     &quot;ClientOutputBufferHardLimit&quot;:512,     Hard capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferSoftLimit&quot;:512,     Soft capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferPersistTime&quot;:60, Duration of the soft limit of the replica buffer (seconds).     &quot;ReplBacklogSize&quot;:512,     Capacity limit of the ring buffer (MB).     &quot;ReplTimeout&quot;:120,        Replication timeout (seconds).     &quot;IsExpireKey&quot;:&quot;true&quot;, Automatically evicts expired keys.]</p><p>For Tidb, the following parameters can be defined:<br>[&quot;tidb_increment_enable&quot;:true,     Incremental migration switch. Valid values: true (enable incremental migration, and the platform extracts the user-created Kafka configuration from the following ticdc_kafka_* fields) and false or not passed (only perform structure and full migration, and ignore all ticdc_kafka_* fields). The value must strictly match the string true (case-insensitive) to enable incremental migration.    &quot;ticdc_kafka_broker&quot;:&quot;1.1.1.1:9092&quot;,     Kafka broker address for TiCDC output (user-created Kafka; the platform is not responsible for creating or reclaiming topics). Required when incremental migration is enabled.    &quot;ticdc_kafka_topic&quot;:&quot;tidb_topic&quot;,     Kafka topic for TiCDC output. Required when incremental migration is enabled (optional for connectivity test scenarios).    &quot;ticdc_kafka_data_format&quot;:&quot;open-protocol&quot;,     Data format. Valid values: open-protocol (default if not passed) and canal-json. Other values fail the check.    &quot;ticdc_kafka_security_protocol&quot;:&quot;PLAINTEXT&quot;,     Transport layer security protocol. Valid values: PLAINTEXT (default, no authentication, and the following authentication fields are ignored), SASL_PLAINTEXT, and SASL_SSL. Other values fail the check.    &quot;ticdc_kafka_sasl_mechanism&quot;:&quot;SCRAM-SHA-256&quot;,     SASL authentication mechanism. Valid values: SCRAM-SHA-256 and SCRAM-SHA-512. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_username&quot;:&quot;user&quot;,     Kafka SASL username. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_password&quot;:&quot;password&quot;,     Kafka SASL password. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL (not trimmed, leading and trailing spaces are allowed).    &quot;ticdc_kafka_ssl_ca_base64_content&quot;:&quot;base64 string&quot;,     Base64-encoded CA certificate content. Only used when security_protocol=SASL_SSL. Optional (empty means trusting the system root certificates).]</p>
     */
    public KeyValuePairOption [] getExtraAttr() {
        return this.ExtraAttr;
    }

    /**
     * Set <p>Other additional information. Extra parameters can be set for specific databases.<br>For Redis, the following parameters can be defined:<br>[&quot;DstWriteMode&quot;:normal,     Target database write mode. Valid values: clearData (clear the data of the target instance), overwrite (execute the task in overwrite mode), and normal (require the target database to be empty; otherwise, the check fails). If not specified, the task is executed in overwrite mode by default.    &quot;IsDstReadOnly&quot;:true,     Specifies whether to set the target database to read-only during migration. Valid values: true (set to read-only) and false (do not set to read-only).     &quot;ClientOutputBufferHardLimit&quot;:512,     Hard capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferSoftLimit&quot;:512,     Soft capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferPersistTime&quot;:60, Duration of the soft limit of the replica buffer (seconds).     &quot;ReplBacklogSize&quot;:512,     Capacity limit of the ring buffer (MB).     &quot;ReplTimeout&quot;:120,        Replication timeout (seconds).     &quot;IsExpireKey&quot;:&quot;true&quot;, Automatically evicts expired keys.]</p><p>For Tidb, the following parameters can be defined:<br>[&quot;tidb_increment_enable&quot;:true,     Incremental migration switch. Valid values: true (enable incremental migration, and the platform extracts the user-created Kafka configuration from the following ticdc_kafka_* fields) and false or not passed (only perform structure and full migration, and ignore all ticdc_kafka_* fields). The value must strictly match the string true (case-insensitive) to enable incremental migration.    &quot;ticdc_kafka_broker&quot;:&quot;1.1.1.1:9092&quot;,     Kafka broker address for TiCDC output (user-created Kafka; the platform is not responsible for creating or reclaiming topics). Required when incremental migration is enabled.    &quot;ticdc_kafka_topic&quot;:&quot;tidb_topic&quot;,     Kafka topic for TiCDC output. Required when incremental migration is enabled (optional for connectivity test scenarios).    &quot;ticdc_kafka_data_format&quot;:&quot;open-protocol&quot;,     Data format. Valid values: open-protocol (default if not passed) and canal-json. Other values fail the check.    &quot;ticdc_kafka_security_protocol&quot;:&quot;PLAINTEXT&quot;,     Transport layer security protocol. Valid values: PLAINTEXT (default, no authentication, and the following authentication fields are ignored), SASL_PLAINTEXT, and SASL_SSL. Other values fail the check.    &quot;ticdc_kafka_sasl_mechanism&quot;:&quot;SCRAM-SHA-256&quot;,     SASL authentication mechanism. Valid values: SCRAM-SHA-256 and SCRAM-SHA-512. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_username&quot;:&quot;user&quot;,     Kafka SASL username. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_password&quot;:&quot;password&quot;,     Kafka SASL password. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL (not trimmed, leading and trailing spaces are allowed).    &quot;ticdc_kafka_ssl_ca_base64_content&quot;:&quot;base64 string&quot;,     Base64-encoded CA certificate content. Only used when security_protocol=SASL_SSL. Optional (empty means trusting the system root certificates).]</p>
     * @param ExtraAttr <p>Other additional information. Extra parameters can be set for specific databases.<br>For Redis, the following parameters can be defined:<br>[&quot;DstWriteMode&quot;:normal,     Target database write mode. Valid values: clearData (clear the data of the target instance), overwrite (execute the task in overwrite mode), and normal (require the target database to be empty; otherwise, the check fails). If not specified, the task is executed in overwrite mode by default.    &quot;IsDstReadOnly&quot;:true,     Specifies whether to set the target database to read-only during migration. Valid values: true (set to read-only) and false (do not set to read-only).     &quot;ClientOutputBufferHardLimit&quot;:512,     Hard capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferSoftLimit&quot;:512,     Soft capacity limit of the replica buffer (MB).     &quot;ClientOutputBufferPersistTime&quot;:60, Duration of the soft limit of the replica buffer (seconds).     &quot;ReplBacklogSize&quot;:512,     Capacity limit of the ring buffer (MB).     &quot;ReplTimeout&quot;:120,        Replication timeout (seconds).     &quot;IsExpireKey&quot;:&quot;true&quot;, Automatically evicts expired keys.]</p><p>For Tidb, the following parameters can be defined:<br>[&quot;tidb_increment_enable&quot;:true,     Incremental migration switch. Valid values: true (enable incremental migration, and the platform extracts the user-created Kafka configuration from the following ticdc_kafka_* fields) and false or not passed (only perform structure and full migration, and ignore all ticdc_kafka_* fields). The value must strictly match the string true (case-insensitive) to enable incremental migration.    &quot;ticdc_kafka_broker&quot;:&quot;1.1.1.1:9092&quot;,     Kafka broker address for TiCDC output (user-created Kafka; the platform is not responsible for creating or reclaiming topics). Required when incremental migration is enabled.    &quot;ticdc_kafka_topic&quot;:&quot;tidb_topic&quot;,     Kafka topic for TiCDC output. Required when incremental migration is enabled (optional for connectivity test scenarios).    &quot;ticdc_kafka_data_format&quot;:&quot;open-protocol&quot;,     Data format. Valid values: open-protocol (default if not passed) and canal-json. Other values fail the check.    &quot;ticdc_kafka_security_protocol&quot;:&quot;PLAINTEXT&quot;,     Transport layer security protocol. Valid values: PLAINTEXT (default, no authentication, and the following authentication fields are ignored), SASL_PLAINTEXT, and SASL_SSL. Other values fail the check.    &quot;ticdc_kafka_sasl_mechanism&quot;:&quot;SCRAM-SHA-256&quot;,     SASL authentication mechanism. Valid values: SCRAM-SHA-256 and SCRAM-SHA-512. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_username&quot;:&quot;user&quot;,     Kafka SASL username. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL.    &quot;ticdc_kafka_password&quot;:&quot;password&quot;,     Kafka SASL password. Required when security_protocol is SASL_PLAINTEXT or SASL_SSL (not trimmed, leading and trailing spaces are allowed).    &quot;ticdc_kafka_ssl_ca_base64_content&quot;:&quot;base64 string&quot;,     Base64-encoded CA certificate content. Only used when security_protocol=SASL_SSL. Optional (empty means trusting the system root certificates).]</p>
     */
    public void setExtraAttr(KeyValuePairOption [] ExtraAttr) {
        this.ExtraAttr = ExtraAttr;
    }

    /**
     * Get <p>pgsql migration category. Valid values: logical (logical migration) and physical (physical migration).</p> 
     * @return MigrateWay <p>pgsql migration category. Valid values: logical (logical migration) and physical (physical migration).</p>
     */
    public String getMigrateWay() {
        return this.MigrateWay;
    }

    /**
     * Set <p>pgsql migration category. Valid values: logical (logical migration) and physical (physical migration).</p>
     * @param MigrateWay <p>pgsql migration category. Valid values: logical (logical migration) and physical (physical migration).</p>
     */
    public void setMigrateWay(String MigrateWay) {
        this.MigrateWay = MigrateWay;
    }

    /**
     * Get <p>Rate limiting parameters in the migration configuration phase.</p> 
     * @return RateLimit <p>Rate limiting parameters in the migration configuration phase.</p>
     */
    public RateLimit getRateLimit() {
        return this.RateLimit;
    }

    /**
     * Set <p>Rate limiting parameters in the migration configuration phase.</p>
     * @param RateLimit <p>Rate limiting parameters in the migration configuration phase.</p>
     */
    public void setRateLimit(RateLimit RateLimit) {
        this.RateLimit = RateLimit;
    }

    /**
     * Get <p>DDL policy for skipping errors.</p> 
     * @return SkipDdlOnError <p>DDL policy for skipping errors.</p>
     */
    public SkipDdlOnError getSkipDdlOnError() {
        return this.SkipDdlOnError;
    }

    /**
     * Set <p>DDL policy for skipping errors.</p>
     * @param SkipDdlOnError <p>DDL policy for skipping errors.</p>
     */
    public void setSkipDdlOnError(SkipDdlOnError SkipDdlOnError) {
        this.SkipDdlOnError = SkipDdlOnError;
    }

    /**
     * Get <p>Account list.</p> 
     * @return AccountList <p>Account list.</p>
     */
    public AccountOption [] getAccountList() {
        return this.AccountList;
    }

    /**
     * Set <p>Account list.</p>
     * @param AccountList <p>Account list.</p>
     */
    public void setAccountList(AccountOption [] AccountList) {
        this.AccountList = AccountList;
    }

    public MigrateOption() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MigrateOption(MigrateOption source) {
        if (source.DatabaseTable != null) {
            this.DatabaseTable = new DatabaseTableObject(source.DatabaseTable);
        }
        if (source.MigrateType != null) {
            this.MigrateType = new String(source.MigrateType);
        }
        if (source.Consistency != null) {
            this.Consistency = new ConsistencyOption(source.Consistency);
        }
        if (source.IsMigrateAccount != null) {
            this.IsMigrateAccount = new Boolean(source.IsMigrateAccount);
        }
        if (source.IsOverrideRoot != null) {
            this.IsOverrideRoot = new Boolean(source.IsOverrideRoot);
        }
        if (source.IsDstReadOnly != null) {
            this.IsDstReadOnly = new Boolean(source.IsDstReadOnly);
        }
        if (source.ExtraAttr != null) {
            this.ExtraAttr = new KeyValuePairOption[source.ExtraAttr.length];
            for (int i = 0; i < source.ExtraAttr.length; i++) {
                this.ExtraAttr[i] = new KeyValuePairOption(source.ExtraAttr[i]);
            }
        }
        if (source.MigrateWay != null) {
            this.MigrateWay = new String(source.MigrateWay);
        }
        if (source.RateLimit != null) {
            this.RateLimit = new RateLimit(source.RateLimit);
        }
        if (source.SkipDdlOnError != null) {
            this.SkipDdlOnError = new SkipDdlOnError(source.SkipDdlOnError);
        }
        if (source.AccountList != null) {
            this.AccountList = new AccountOption[source.AccountList.length];
            for (int i = 0; i < source.AccountList.length; i++) {
                this.AccountList[i] = new AccountOption(source.AccountList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "DatabaseTable.", this.DatabaseTable);
        this.setParamSimple(map, prefix + "MigrateType", this.MigrateType);
        this.setParamObj(map, prefix + "Consistency.", this.Consistency);
        this.setParamSimple(map, prefix + "IsMigrateAccount", this.IsMigrateAccount);
        this.setParamSimple(map, prefix + "IsOverrideRoot", this.IsOverrideRoot);
        this.setParamSimple(map, prefix + "IsDstReadOnly", this.IsDstReadOnly);
        this.setParamArrayObj(map, prefix + "ExtraAttr.", this.ExtraAttr);
        this.setParamSimple(map, prefix + "MigrateWay", this.MigrateWay);
        this.setParamObj(map, prefix + "RateLimit.", this.RateLimit);
        this.setParamObj(map, prefix + "SkipDdlOnError.", this.SkipDdlOnError);
        this.setParamArrayObj(map, prefix + "AccountList.", this.AccountList);

    }
}

