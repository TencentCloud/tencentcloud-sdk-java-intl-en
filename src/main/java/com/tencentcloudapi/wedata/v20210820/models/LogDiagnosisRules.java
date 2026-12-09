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
package com.tencentcloudapi.wedata.v20210820.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LogDiagnosisRules extends AbstractModel {

    /**
    * <p>id</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>errorCode</p>
    */
    @SerializedName("ErrorCode")
    @Expose
    private Long ErrorCode;

    /**
    * <p>createTime</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>lastUpdate</p>
    */
    @SerializedName("LastUpdate")
    @Expose
    private String LastUpdate;

    /**
    * <p>owner</p>
    */
    @SerializedName("Owner")
    @Expose
    private String Owner;

    /**
    * <p>Exception summary</p>
    */
    @SerializedName("ErrorTitle")
    @Expose
    private String ErrorTitle;

    /**
    * <p>Exception keyword</p>
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * <p>Exception cause</p>
    */
    @SerializedName("ErrorReason")
    @Expose
    private String ErrorReason;

    /**
    * <p>Solution</p>
    */
    @SerializedName("ErrorSolution")
    @Expose
    private String ErrorSolution;

    /**
    * <p>Display order</p>
    */
    @SerializedName("ErrorOrder")
    @Expose
    private String ErrorOrder;

    /**
    * <p>Example</p>
    */
    @SerializedName("ErrorExample")
    @Expose
    private String ErrorExample;

    /**
    * <p>Extended description</p>
    */
    @SerializedName("ExtToolsUrl")
    @Expose
    private String ExtToolsUrl;

    /**
    * <p>Exception level</p>
    */
    @SerializedName("ErrorLevel")
    @Expose
    private String ErrorLevel;

    /**
    * <p>Exception type: user/system</p>
    */
    @SerializedName("ErrorTypeAggregation")
    @Expose
    private String ErrorTypeAggregation;

    /**
    * <p>Exception system type</p>
    */
    @SerializedName("ErrorSystem")
    @Expose
    private String ErrorSystem;

    /**
    * <p>Exception log source</p>
    */
    @SerializedName("ErrorLogSystem")
    @Expose
    private String ErrorLogSystem;

    /**
     * Get <p>id</p> 
     * @return Id <p>id</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>id</p>
     * @param Id <p>id</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>errorCode</p> 
     * @return ErrorCode <p>errorCode</p>
     */
    public Long getErrorCode() {
        return this.ErrorCode;
    }

    /**
     * Set <p>errorCode</p>
     * @param ErrorCode <p>errorCode</p>
     */
    public void setErrorCode(Long ErrorCode) {
        this.ErrorCode = ErrorCode;
    }

    /**
     * Get <p>createTime</p> 
     * @return CreateTime <p>createTime</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>createTime</p>
     * @param CreateTime <p>createTime</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>lastUpdate</p> 
     * @return LastUpdate <p>lastUpdate</p>
     */
    public String getLastUpdate() {
        return this.LastUpdate;
    }

    /**
     * Set <p>lastUpdate</p>
     * @param LastUpdate <p>lastUpdate</p>
     */
    public void setLastUpdate(String LastUpdate) {
        this.LastUpdate = LastUpdate;
    }

    /**
     * Get <p>owner</p> 
     * @return Owner <p>owner</p>
     */
    public String getOwner() {
        return this.Owner;
    }

    /**
     * Set <p>owner</p>
     * @param Owner <p>owner</p>
     */
    public void setOwner(String Owner) {
        this.Owner = Owner;
    }

    /**
     * Get <p>Exception summary</p> 
     * @return ErrorTitle <p>Exception summary</p>
     */
    public String getErrorTitle() {
        return this.ErrorTitle;
    }

    /**
     * Set <p>Exception summary</p>
     * @param ErrorTitle <p>Exception summary</p>
     */
    public void setErrorTitle(String ErrorTitle) {
        this.ErrorTitle = ErrorTitle;
    }

    /**
     * Get <p>Exception keyword</p> 
     * @return ErrorMessage <p>Exception keyword</p>
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set <p>Exception keyword</p>
     * @param ErrorMessage <p>Exception keyword</p>
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get <p>Exception cause</p> 
     * @return ErrorReason <p>Exception cause</p>
     */
    public String getErrorReason() {
        return this.ErrorReason;
    }

    /**
     * Set <p>Exception cause</p>
     * @param ErrorReason <p>Exception cause</p>
     */
    public void setErrorReason(String ErrorReason) {
        this.ErrorReason = ErrorReason;
    }

    /**
     * Get <p>Solution</p> 
     * @return ErrorSolution <p>Solution</p>
     */
    public String getErrorSolution() {
        return this.ErrorSolution;
    }

    /**
     * Set <p>Solution</p>
     * @param ErrorSolution <p>Solution</p>
     */
    public void setErrorSolution(String ErrorSolution) {
        this.ErrorSolution = ErrorSolution;
    }

    /**
     * Get <p>Display order</p> 
     * @return ErrorOrder <p>Display order</p>
     */
    public String getErrorOrder() {
        return this.ErrorOrder;
    }

    /**
     * Set <p>Display order</p>
     * @param ErrorOrder <p>Display order</p>
     */
    public void setErrorOrder(String ErrorOrder) {
        this.ErrorOrder = ErrorOrder;
    }

    /**
     * Get <p>Example</p> 
     * @return ErrorExample <p>Example</p>
     */
    public String getErrorExample() {
        return this.ErrorExample;
    }

    /**
     * Set <p>Example</p>
     * @param ErrorExample <p>Example</p>
     */
    public void setErrorExample(String ErrorExample) {
        this.ErrorExample = ErrorExample;
    }

    /**
     * Get <p>Extended description</p> 
     * @return ExtToolsUrl <p>Extended description</p>
     */
    public String getExtToolsUrl() {
        return this.ExtToolsUrl;
    }

    /**
     * Set <p>Extended description</p>
     * @param ExtToolsUrl <p>Extended description</p>
     */
    public void setExtToolsUrl(String ExtToolsUrl) {
        this.ExtToolsUrl = ExtToolsUrl;
    }

    /**
     * Get <p>Exception level</p> 
     * @return ErrorLevel <p>Exception level</p>
     */
    public String getErrorLevel() {
        return this.ErrorLevel;
    }

    /**
     * Set <p>Exception level</p>
     * @param ErrorLevel <p>Exception level</p>
     */
    public void setErrorLevel(String ErrorLevel) {
        this.ErrorLevel = ErrorLevel;
    }

    /**
     * Get <p>Exception type: user/system</p> 
     * @return ErrorTypeAggregation <p>Exception type: user/system</p>
     */
    public String getErrorTypeAggregation() {
        return this.ErrorTypeAggregation;
    }

    /**
     * Set <p>Exception type: user/system</p>
     * @param ErrorTypeAggregation <p>Exception type: user/system</p>
     */
    public void setErrorTypeAggregation(String ErrorTypeAggregation) {
        this.ErrorTypeAggregation = ErrorTypeAggregation;
    }

    /**
     * Get <p>Exception system type</p> 
     * @return ErrorSystem <p>Exception system type</p>
     */
    public String getErrorSystem() {
        return this.ErrorSystem;
    }

    /**
     * Set <p>Exception system type</p>
     * @param ErrorSystem <p>Exception system type</p>
     */
    public void setErrorSystem(String ErrorSystem) {
        this.ErrorSystem = ErrorSystem;
    }

    /**
     * Get <p>Exception log source</p> 
     * @return ErrorLogSystem <p>Exception log source</p>
     */
    public String getErrorLogSystem() {
        return this.ErrorLogSystem;
    }

    /**
     * Set <p>Exception log source</p>
     * @param ErrorLogSystem <p>Exception log source</p>
     */
    public void setErrorLogSystem(String ErrorLogSystem) {
        this.ErrorLogSystem = ErrorLogSystem;
    }

    public LogDiagnosisRules() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LogDiagnosisRules(LogDiagnosisRules source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.ErrorCode != null) {
            this.ErrorCode = new Long(source.ErrorCode);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.LastUpdate != null) {
            this.LastUpdate = new String(source.LastUpdate);
        }
        if (source.Owner != null) {
            this.Owner = new String(source.Owner);
        }
        if (source.ErrorTitle != null) {
            this.ErrorTitle = new String(source.ErrorTitle);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.ErrorReason != null) {
            this.ErrorReason = new String(source.ErrorReason);
        }
        if (source.ErrorSolution != null) {
            this.ErrorSolution = new String(source.ErrorSolution);
        }
        if (source.ErrorOrder != null) {
            this.ErrorOrder = new String(source.ErrorOrder);
        }
        if (source.ErrorExample != null) {
            this.ErrorExample = new String(source.ErrorExample);
        }
        if (source.ExtToolsUrl != null) {
            this.ExtToolsUrl = new String(source.ExtToolsUrl);
        }
        if (source.ErrorLevel != null) {
            this.ErrorLevel = new String(source.ErrorLevel);
        }
        if (source.ErrorTypeAggregation != null) {
            this.ErrorTypeAggregation = new String(source.ErrorTypeAggregation);
        }
        if (source.ErrorSystem != null) {
            this.ErrorSystem = new String(source.ErrorSystem);
        }
        if (source.ErrorLogSystem != null) {
            this.ErrorLogSystem = new String(source.ErrorLogSystem);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "ErrorCode", this.ErrorCode);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "LastUpdate", this.LastUpdate);
        this.setParamSimple(map, prefix + "Owner", this.Owner);
        this.setParamSimple(map, prefix + "ErrorTitle", this.ErrorTitle);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamSimple(map, prefix + "ErrorReason", this.ErrorReason);
        this.setParamSimple(map, prefix + "ErrorSolution", this.ErrorSolution);
        this.setParamSimple(map, prefix + "ErrorOrder", this.ErrorOrder);
        this.setParamSimple(map, prefix + "ErrorExample", this.ErrorExample);
        this.setParamSimple(map, prefix + "ExtToolsUrl", this.ExtToolsUrl);
        this.setParamSimple(map, prefix + "ErrorLevel", this.ErrorLevel);
        this.setParamSimple(map, prefix + "ErrorTypeAggregation", this.ErrorTypeAggregation);
        this.setParamSimple(map, prefix + "ErrorSystem", this.ErrorSystem);
        this.setParamSimple(map, prefix + "ErrorLogSystem", this.ErrorLogSystem);

    }
}

