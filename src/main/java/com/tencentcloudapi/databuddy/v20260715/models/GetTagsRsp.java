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

public class GetTagsRsp extends AbstractModel {

    /**
    * Response message
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * List of tag information results, corresponding to the order of the request parameter QueryItems.
    */
    @SerializedName("Items")
    @Expose
    private TagInfoResult [] Items;

    /**
     * Get Response message 
     * @return Message Response message
     */
    public String getMessage() {
        return this.Message;
    }

    /**
     * Set Response message
     * @param Message Response message
     */
    public void setMessage(String Message) {
        this.Message = Message;
    }

    /**
     * Get List of tag information results, corresponding to the order of the request parameter QueryItems. 
     * @return Items List of tag information results, corresponding to the order of the request parameter QueryItems.
     */
    public TagInfoResult [] getItems() {
        return this.Items;
    }

    /**
     * Set List of tag information results, corresponding to the order of the request parameter QueryItems.
     * @param Items List of tag information results, corresponding to the order of the request parameter QueryItems.
     */
    public void setItems(TagInfoResult [] Items) {
        this.Items = Items;
    }

    public GetTagsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GetTagsRsp(GetTagsRsp source) {
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.Items != null) {
            this.Items = new TagInfoResult[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new TagInfoResult(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}

