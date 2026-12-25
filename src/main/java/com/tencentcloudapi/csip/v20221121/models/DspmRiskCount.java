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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DspmRiskCount extends AbstractModel {

    /**
    * <p>Number of pending risks</p>
    */
    @SerializedName("UnprocessedRisk")
    @Expose
    private Long UnprocessedRisk;

    /**
    * <p>Number of configuration risks</p>
    */
    @SerializedName("ConfigurationRisk")
    @Expose
    private Long ConfigurationRisk;

    /**
    * <p>Baseline risk count</p>
    */
    @SerializedName("BaselineDeviation")
    @Expose
    private Long BaselineDeviation;

    /**
    * <p>Number of leakage risks</p>
    */
    @SerializedName("LeakDetection")
    @Expose
    private Long LeakDetection;

    /**
    * <p>Number of SQL abnormal behavior risks</p>
    */
    @SerializedName("SQLBehaviorAnomaly")
    @Expose
    private Long SQLBehaviorAnomaly;

    /**
    * <p>Number of permission exception risks</p>
    */
    @SerializedName("PermissionAnomaly")
    @Expose
    private Long PermissionAnomaly;

    /**
    * <p>Number of login behavior anomaly risks</p>
    */
    @SerializedName("LoginBehaviorAnomaly")
    @Expose
    private Long LoginBehaviorAnomaly;

    /**
    * <p>Number of attack surface risks</p>
    */
    @SerializedName("AttackSurfaceRisk")
    @Expose
    private Long AttackSurfaceRisk;

    /**
    * <p>Count of sensitive operations on the account</p>
    */
    @SerializedName("AccountSensitiveOperation")
    @Expose
    private Long AccountSensitiveOperation;

    /**
    * <p>Number of pending alarms</p>
    */
    @SerializedName("UnprocessedAlarm")
    @Expose
    private Long UnprocessedAlarm;

    /**
    * <p>Add new event alarm</p>
    */
    @SerializedName("NumOfNewAlarmEvent")
    @Expose
    private Long NumOfNewAlarmEvent;

    /**
    * <p>New configuration risk</p>
    */
    @SerializedName("NumOfNewConfigRisk")
    @Expose
    private Long NumOfNewConfigRisk;

    /**
    * <p>Number of account risk entries</p>
    */
    @SerializedName("AccountRisk")
    @Expose
    private Long AccountRisk;

    /**
    * <p>Number of configuration risk entries</p>
    */
    @SerializedName("ConfigRisk")
    @Expose
    private Long ConfigRisk;

    /**
     * Get <p>Number of pending risks</p> 
     * @return UnprocessedRisk <p>Number of pending risks</p>
     */
    public Long getUnprocessedRisk() {
        return this.UnprocessedRisk;
    }

    /**
     * Set <p>Number of pending risks</p>
     * @param UnprocessedRisk <p>Number of pending risks</p>
     */
    public void setUnprocessedRisk(Long UnprocessedRisk) {
        this.UnprocessedRisk = UnprocessedRisk;
    }

    /**
     * Get <p>Number of configuration risks</p> 
     * @return ConfigurationRisk <p>Number of configuration risks</p>
     * @deprecated
     */
    @Deprecated
    public Long getConfigurationRisk() {
        return this.ConfigurationRisk;
    }

    /**
     * Set <p>Number of configuration risks</p>
     * @param ConfigurationRisk <p>Number of configuration risks</p>
     * @deprecated
     */
    @Deprecated
    public void setConfigurationRisk(Long ConfigurationRisk) {
        this.ConfigurationRisk = ConfigurationRisk;
    }

    /**
     * Get <p>Baseline risk count</p> 
     * @return BaselineDeviation <p>Baseline risk count</p>
     * @deprecated
     */
    @Deprecated
    public Long getBaselineDeviation() {
        return this.BaselineDeviation;
    }

    /**
     * Set <p>Baseline risk count</p>
     * @param BaselineDeviation <p>Baseline risk count</p>
     * @deprecated
     */
    @Deprecated
    public void setBaselineDeviation(Long BaselineDeviation) {
        this.BaselineDeviation = BaselineDeviation;
    }

    /**
     * Get <p>Number of leakage risks</p> 
     * @return LeakDetection <p>Number of leakage risks</p>
     * @deprecated
     */
    @Deprecated
    public Long getLeakDetection() {
        return this.LeakDetection;
    }

    /**
     * Set <p>Number of leakage risks</p>
     * @param LeakDetection <p>Number of leakage risks</p>
     * @deprecated
     */
    @Deprecated
    public void setLeakDetection(Long LeakDetection) {
        this.LeakDetection = LeakDetection;
    }

    /**
     * Get <p>Number of SQL abnormal behavior risks</p> 
     * @return SQLBehaviorAnomaly <p>Number of SQL abnormal behavior risks</p>
     */
    public Long getSQLBehaviorAnomaly() {
        return this.SQLBehaviorAnomaly;
    }

    /**
     * Set <p>Number of SQL abnormal behavior risks</p>
     * @param SQLBehaviorAnomaly <p>Number of SQL abnormal behavior risks</p>
     */
    public void setSQLBehaviorAnomaly(Long SQLBehaviorAnomaly) {
        this.SQLBehaviorAnomaly = SQLBehaviorAnomaly;
    }

    /**
     * Get <p>Number of permission exception risks</p> 
     * @return PermissionAnomaly <p>Number of permission exception risks</p>
     */
    public Long getPermissionAnomaly() {
        return this.PermissionAnomaly;
    }

    /**
     * Set <p>Number of permission exception risks</p>
     * @param PermissionAnomaly <p>Number of permission exception risks</p>
     */
    public void setPermissionAnomaly(Long PermissionAnomaly) {
        this.PermissionAnomaly = PermissionAnomaly;
    }

    /**
     * Get <p>Number of login behavior anomaly risks</p> 
     * @return LoginBehaviorAnomaly <p>Number of login behavior anomaly risks</p>
     */
    public Long getLoginBehaviorAnomaly() {
        return this.LoginBehaviorAnomaly;
    }

    /**
     * Set <p>Number of login behavior anomaly risks</p>
     * @param LoginBehaviorAnomaly <p>Number of login behavior anomaly risks</p>
     */
    public void setLoginBehaviorAnomaly(Long LoginBehaviorAnomaly) {
        this.LoginBehaviorAnomaly = LoginBehaviorAnomaly;
    }

    /**
     * Get <p>Number of attack surface risks</p> 
     * @return AttackSurfaceRisk <p>Number of attack surface risks</p>
     */
    public Long getAttackSurfaceRisk() {
        return this.AttackSurfaceRisk;
    }

    /**
     * Set <p>Number of attack surface risks</p>
     * @param AttackSurfaceRisk <p>Number of attack surface risks</p>
     */
    public void setAttackSurfaceRisk(Long AttackSurfaceRisk) {
        this.AttackSurfaceRisk = AttackSurfaceRisk;
    }

    /**
     * Get <p>Count of sensitive operations on the account</p> 
     * @return AccountSensitiveOperation <p>Count of sensitive operations on the account</p>
     */
    public Long getAccountSensitiveOperation() {
        return this.AccountSensitiveOperation;
    }

    /**
     * Set <p>Count of sensitive operations on the account</p>
     * @param AccountSensitiveOperation <p>Count of sensitive operations on the account</p>
     */
    public void setAccountSensitiveOperation(Long AccountSensitiveOperation) {
        this.AccountSensitiveOperation = AccountSensitiveOperation;
    }

    /**
     * Get <p>Number of pending alarms</p> 
     * @return UnprocessedAlarm <p>Number of pending alarms</p>
     */
    public Long getUnprocessedAlarm() {
        return this.UnprocessedAlarm;
    }

    /**
     * Set <p>Number of pending alarms</p>
     * @param UnprocessedAlarm <p>Number of pending alarms</p>
     */
    public void setUnprocessedAlarm(Long UnprocessedAlarm) {
        this.UnprocessedAlarm = UnprocessedAlarm;
    }

    /**
     * Get <p>Add new event alarm</p> 
     * @return NumOfNewAlarmEvent <p>Add new event alarm</p>
     */
    public Long getNumOfNewAlarmEvent() {
        return this.NumOfNewAlarmEvent;
    }

    /**
     * Set <p>Add new event alarm</p>
     * @param NumOfNewAlarmEvent <p>Add new event alarm</p>
     */
    public void setNumOfNewAlarmEvent(Long NumOfNewAlarmEvent) {
        this.NumOfNewAlarmEvent = NumOfNewAlarmEvent;
    }

    /**
     * Get <p>New configuration risk</p> 
     * @return NumOfNewConfigRisk <p>New configuration risk</p>
     */
    public Long getNumOfNewConfigRisk() {
        return this.NumOfNewConfigRisk;
    }

    /**
     * Set <p>New configuration risk</p>
     * @param NumOfNewConfigRisk <p>New configuration risk</p>
     */
    public void setNumOfNewConfigRisk(Long NumOfNewConfigRisk) {
        this.NumOfNewConfigRisk = NumOfNewConfigRisk;
    }

    /**
     * Get <p>Number of account risk entries</p> 
     * @return AccountRisk <p>Number of account risk entries</p>
     */
    public Long getAccountRisk() {
        return this.AccountRisk;
    }

    /**
     * Set <p>Number of account risk entries</p>
     * @param AccountRisk <p>Number of account risk entries</p>
     */
    public void setAccountRisk(Long AccountRisk) {
        this.AccountRisk = AccountRisk;
    }

    /**
     * Get <p>Number of configuration risk entries</p> 
     * @return ConfigRisk <p>Number of configuration risk entries</p>
     */
    public Long getConfigRisk() {
        return this.ConfigRisk;
    }

    /**
     * Set <p>Number of configuration risk entries</p>
     * @param ConfigRisk <p>Number of configuration risk entries</p>
     */
    public void setConfigRisk(Long ConfigRisk) {
        this.ConfigRisk = ConfigRisk;
    }

    public DspmRiskCount() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DspmRiskCount(DspmRiskCount source) {
        if (source.UnprocessedRisk != null) {
            this.UnprocessedRisk = new Long(source.UnprocessedRisk);
        }
        if (source.ConfigurationRisk != null) {
            this.ConfigurationRisk = new Long(source.ConfigurationRisk);
        }
        if (source.BaselineDeviation != null) {
            this.BaselineDeviation = new Long(source.BaselineDeviation);
        }
        if (source.LeakDetection != null) {
            this.LeakDetection = new Long(source.LeakDetection);
        }
        if (source.SQLBehaviorAnomaly != null) {
            this.SQLBehaviorAnomaly = new Long(source.SQLBehaviorAnomaly);
        }
        if (source.PermissionAnomaly != null) {
            this.PermissionAnomaly = new Long(source.PermissionAnomaly);
        }
        if (source.LoginBehaviorAnomaly != null) {
            this.LoginBehaviorAnomaly = new Long(source.LoginBehaviorAnomaly);
        }
        if (source.AttackSurfaceRisk != null) {
            this.AttackSurfaceRisk = new Long(source.AttackSurfaceRisk);
        }
        if (source.AccountSensitiveOperation != null) {
            this.AccountSensitiveOperation = new Long(source.AccountSensitiveOperation);
        }
        if (source.UnprocessedAlarm != null) {
            this.UnprocessedAlarm = new Long(source.UnprocessedAlarm);
        }
        if (source.NumOfNewAlarmEvent != null) {
            this.NumOfNewAlarmEvent = new Long(source.NumOfNewAlarmEvent);
        }
        if (source.NumOfNewConfigRisk != null) {
            this.NumOfNewConfigRisk = new Long(source.NumOfNewConfigRisk);
        }
        if (source.AccountRisk != null) {
            this.AccountRisk = new Long(source.AccountRisk);
        }
        if (source.ConfigRisk != null) {
            this.ConfigRisk = new Long(source.ConfigRisk);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UnprocessedRisk", this.UnprocessedRisk);
        this.setParamSimple(map, prefix + "ConfigurationRisk", this.ConfigurationRisk);
        this.setParamSimple(map, prefix + "BaselineDeviation", this.BaselineDeviation);
        this.setParamSimple(map, prefix + "LeakDetection", this.LeakDetection);
        this.setParamSimple(map, prefix + "SQLBehaviorAnomaly", this.SQLBehaviorAnomaly);
        this.setParamSimple(map, prefix + "PermissionAnomaly", this.PermissionAnomaly);
        this.setParamSimple(map, prefix + "LoginBehaviorAnomaly", this.LoginBehaviorAnomaly);
        this.setParamSimple(map, prefix + "AttackSurfaceRisk", this.AttackSurfaceRisk);
        this.setParamSimple(map, prefix + "AccountSensitiveOperation", this.AccountSensitiveOperation);
        this.setParamSimple(map, prefix + "UnprocessedAlarm", this.UnprocessedAlarm);
        this.setParamSimple(map, prefix + "NumOfNewAlarmEvent", this.NumOfNewAlarmEvent);
        this.setParamSimple(map, prefix + "NumOfNewConfigRisk", this.NumOfNewConfigRisk);
        this.setParamSimple(map, prefix + "AccountRisk", this.AccountRisk);
        this.setParamSimple(map, prefix + "ConfigRisk", this.ConfigRisk);

    }
}

