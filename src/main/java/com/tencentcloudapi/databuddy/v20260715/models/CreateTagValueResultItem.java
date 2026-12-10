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

public class CreateTagValueResultItem extends AbstractModel {

    /**
    * Tag value content (backfilled with the request parameter TagValues[].TagValue)
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * Tag value ID. It is non-zero when Result=1, and 0 when Result=2.
    */
    @SerializedName("TagValueId")
    @Expose
    private String TagValueId;

    /**
    * Status code of the processing result. 1-Success, 2-Failure.
    */
    @SerializedName("Result")
    @Expose
    private Long Result;

    /**
    * Indicates whether it is newly added this time. True-Newly created this time, false-Existing and reused.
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
     * Get Tag value content (backfilled with the request parameter TagValues[].TagValue) 
     * @return TagValue Tag value content (backfilled with the request parameter TagValues[].TagValue)
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set Tag value content (backfilled with the request parameter TagValues[].TagValue)
     * @param TagValue Tag value content (backfilled with the request parameter TagValues[].TagValue)
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get Tag value ID. It is non-zero when Result=1, and 0 when Result=2. 
     * @return TagValueId Tag value ID. It is non-zero when Result=1, and 0 when Result=2.
     */
    public String getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set Tag value ID. It is non-zero when Result=1, and 0 when Result=2.
     * @param TagValueId Tag value ID. It is non-zero when Result=1, and 0 when Result=2.
     */
    public void setTagValueId(String TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get Status code of the processing result. 1-Success, 2-Failure. 
     * @return Result Status code of the processing result. 1-Success, 2-Failure.
     */
    public Long getResult() {
        return this.Result;
    }

    /**
     * Set Status code of the processing result. 1-Success, 2-Failure.
     * @param Result Status code of the processing result. 1-Success, 2-Failure.
     */
    public void setResult(Long Result) {
        this.Result = Result;
    }

    /**
     * Get Indicates whether it is newly added this time. True-Newly created this time, false-Existing and reused. 
     * @return IsNewAdd Indicates whether it is newly added this time. True-Newly created this time, false-Existing and reused.
     */
    public Boolean getIsNewAdd() {
        return this.IsNewAdd;
    }

    /**
     * Set Indicates whether it is newly added this time. True-Newly created this time, false-Existing and reused.
     * @param IsNewAdd Indicates whether it is newly added this time. True-Newly created this time, false-Existing and reused.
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

    public CreateTagValueResultItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagValueResultItem(CreateTagValueResultItem source) {
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.TagValueId != null) {
            this.TagValueId = new String(source.TagValueId);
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
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "Result", this.Result);
        this.setParamSimple(map, prefix + "IsNewAdd", this.IsNewAdd);
        this.setParamSimple(map, prefix + "ErrorCode", this.ErrorCode);
        this.setParamSimple(map, prefix + "ErrorMessage", this.ErrorMessage);

    }
}

