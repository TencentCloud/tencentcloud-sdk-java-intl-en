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

public class AttachAssetTagResult extends AbstractModel {

    /**
    * Indicates whether the asset is successfully tagged.
    */
    @SerializedName("Success")
    @Expose
    private Boolean Success;

    /**
    * Error message if failed, empty if succeeded.
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
     * Get Indicates whether the asset is successfully tagged. 
     * @return Success Indicates whether the asset is successfully tagged.
     */
    public Boolean getSuccess() {
        return this.Success;
    }

    /**
     * Set Indicates whether the asset is successfully tagged.
     * @param Success Indicates whether the asset is successfully tagged.
     */
    public void setSuccess(Boolean Success) {
        this.Success = Success;
    }

    /**
     * Get Error message if failed, empty if succeeded. 
     * @return Message Error message if failed, empty if succeeded.
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set Error message if failed, empty if succeeded.
     * @param Message Error message if failed, empty if succeeded.
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    public AttachAssetTagResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AttachAssetTagResult(AttachAssetTagResult source) {
        if (source.Success != null) {
            this.Success = new Boolean(source.Success);
        }
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Success", this.Success);
        this.setParamSimple(map, prefix + "Message", this.Message);

    }
}

