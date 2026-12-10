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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateTagResultItem extends AbstractModel {

    /**
    * Tag name (backfilled from the request parameter Tags[].Name)
    */
    @SerializedName("TagName")
    @Expose
    private String TagName;

    /**
    * Tag ID. It is non-zero when Result=1, and 0 when Result=2.
    */
    @SerializedName("TagId")
    @Expose
    private String TagId;

    /**
    * Status code of the processing result. 1-Success (including reuse of the same name), 2-Failure.
    */
    @SerializedName("Result")
    @Expose
    private Long Result;

    /**
    * Indicates whether it is newly added this time. True-Newly created this time, false-Reused because the same name already exists.
    */
    @SerializedName("IsNewAdd")
    @Expose
    private Boolean IsNewAdd;

    /**
    * Error code of the failure (non-empty when Result=2)
    */
    @SerializedName("ErrorCode")
    @Expose
    private String ErrorCode;

    /**
    * Error message of the failure (non-empty when Result=2)
    */
    @SerializedName("ErrorMessage")
    @Expose
    private String ErrorMessage;

    /**
    * Creation result of tag values under this tag (the order corresponds to the request parameter Tags[i].TagValues[])
    */
    @SerializedName("TagValues")
    @Expose
    private CreateTagValueResultItem [] TagValues;

    /**
     * Get Tag name (backfilled from the request parameter Tags[].Name) 
     * @return TagName Tag name (backfilled from the request parameter Tags[].Name)
     */
    public String getTagName() {
        return this.TagName;
    }

    /**
     * Set Tag name (backfilled from the request parameter Tags[].Name)
     * @param TagName Tag name (backfilled from the request parameter Tags[].Name)
     */
    public void setTagName(String TagName) {
        this.TagName = TagName;
    }

    /**
     * Get Tag ID. It is non-zero when Result=1, and 0 when Result=2. 
     * @return TagId Tag ID. It is non-zero when Result=1, and 0 when Result=2.
     */
    public String getTagId() {
        return this.TagId;
    }

    /**
     * Set Tag ID. It is non-zero when Result=1, and 0 when Result=2.
     * @param TagId Tag ID. It is non-zero when Result=1, and 0 when Result=2.
     */
    public void setTagId(String TagId) {
        this.TagId = TagId;
    }

    /**
     * Get Status code of the processing result. 1-Success (including reuse of the same name), 2-Failure. 
     * @return Result Status code of the processing result. 1-Success (including reuse of the same name), 2-Failure.
     */
    public Long getResult() {
        return this.Result;
    }

    /**
     * Set Status code of the processing result. 1-Success (including reuse of the same name), 2-Failure.
     * @param Result Status code of the processing result. 1-Success (including reuse of the same name), 2-Failure.
     */
    public void setResult(Long Result) {
        this.Result = Result;
    }

    /**
     * Get Indicates whether it is newly added this time. True-Newly created this time, false-Reused because the same name already exists. 
     * @return IsNewAdd Indicates whether it is newly added this time. True-Newly created this time, false-Reused because the same name already exists.
     */
    public Boolean getIsNewAdd() {
        return this.IsNewAdd;
    }

    /**
     * Set Indicates whether it is newly added this time. True-Newly created this time, false-Reused because the same name already exists.
     * @param IsNewAdd Indicates whether it is newly added this time. True-Newly created this time, false-Reused because the same name already exists.
     */
    public void setIsNewAdd(Boolean IsNewAdd) {
        this.IsNewAdd = IsNewAdd;
    }

    /**
     * Get Error code of the failure (non-empty when Result=2) 
     * @return ErrorCode Error code of the failure (non-empty when Result=2)
     */
    public String getErrorCode() {
        return this.ErrorCode;
    }

    /**
     * Set Error code of the failure (non-empty when Result=2)
     * @param ErrorCode Error code of the failure (non-empty when Result=2)
     */
    public void setErrorCode(String ErrorCode) {
        this.ErrorCode = ErrorCode;
    }

    /**
     * Get Error message of the failure (non-empty when Result=2) 
     * @return ErrorMessage Error message of the failure (non-empty when Result=2)
     */
    public String getErrorMessage() {
        return this.ErrorMessage;
    }

    /**
     * Set Error message of the failure (non-empty when Result=2)
     * @param ErrorMessage Error message of the failure (non-empty when Result=2)
     */
    public void setErrorMessage(String ErrorMessage) {
        this.ErrorMessage = ErrorMessage;
    }

    /**
     * Get Creation result of tag values under this tag (the order corresponds to the request parameter Tags[i].TagValues[]) 
     * @return TagValues Creation result of tag values under this tag (the order corresponds to the request parameter Tags[i].TagValues[])
     */
    public CreateTagValueResultItem [] getTagValues() {
        return this.TagValues;
    }

    /**
     * Set Creation result of tag values under this tag (the order corresponds to the request parameter Tags[i].TagValues[])
     * @param TagValues Creation result of tag values under this tag (the order corresponds to the request parameter Tags[i].TagValues[])
     */
    public void setTagValues(CreateTagValueResultItem [] TagValues) {
        this.TagValues = TagValues;
    }

    public CreateTagResultItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagResultItem(CreateTagResultItem source) {
        if (source.TagName != null) {
            this.TagName = new String(source.TagName);
        }
        if (source.TagId != null) {
            this.TagId = new String(source.TagId);
        }
        if (source.Result != null) {
            this.Result = new Long(source.Result);
        }
        if (source.IsNewAdd != null) {
            this.IsNewAdd = new Boolean(source.IsNewAdd);
        }
        if (source.ErrorCode != null) {
            this.ErrorCode = new String(source.ErrorCode);
        }
        if (source.ErrorMessage != null) {
            this.ErrorMessage = new String(source.ErrorMessage);
        }
        if (source.TagValues != null) {
            this.TagValues = new CreateTagValueResultItem[source.TagValues.length];
            for (int i = 0; i < source.TagValues.length; i++) {
                this.TagValues[i] = new CreateTagValueResultItem(source.TagValues[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagName", this.TagName);
        this.setParamSimple(map, prefix + "TagId", this.TagId);
        this.setParamSimple(map, prefix + "Result", this.Result);
        this.setParamSimple(map, prefix + "IsNewAdd", this.IsNewAdd);
        this.setParamSimple(map, prefix + "ErrorCode", this.ErrorCode);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);
        this.setParamArrayObj(map, prefix + "TagValues.", this.TagValues);

    }
}

