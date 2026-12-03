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
package com.tencentcloudapi.antiddos.v20250903.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateProtectionRequest extends AbstractModel {

    /**
    * <p>Protection instance name.</p><p>Input limit: The protection instance name can contain up to 60 characters and must be unique under the same root account.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection, available only when the current root account has subscribed to any protection capacity add-on.</li></ul><p>Available protection levels vary by subscription plan, and the types of protected resources and protection capacity that can be connected also vary accordingly. For details, see <a href="https://www.tencentcloud.com/document/product/297/137986?from_cn_redirect=1">DDoS Protection Capacity Description</a>.</p>
    */
    @SerializedName("ProtectionLevel")
    @Expose
    private String ProtectionLevel;

    /**
    * <p>Tag. It is used for permission control and cost allocation of protection instances.<p>You need to first create the corresponding tag in the <a href="https://console.tencentcloud.com/tag/taglist">Tag Console</a> before you can pass in the tag key and tag value here.</p></p>
    */
    @SerializedName("Tags")
    @Expose
    private TagInfo [] Tags;

    /**
     * Get <p>Protection instance name.</p><p>Input limit: The protection instance name can contain up to 60 characters and must be unique under the same root account.</p> 
     * @return Name <p>Protection instance name.</p><p>Input limit: The protection instance name can contain up to 60 characters and must be unique under the same root account.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Protection instance name.</p><p>Input limit: The protection instance name can contain up to 60 characters and must be unique under the same root account.</p>
     * @param Name <p>Protection instance name.</p><p>Input limit: The protection instance name can contain up to 60 characters and must be unique under the same root account.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection, available only when the current root account has subscribed to any protection capacity add-on.</li></ul><p>Available protection levels vary by subscription plan, and the types of protected resources and protection capacity that can be connected also vary accordingly. For details, see <a href="https://www.tencentcloud.com/document/product/297/137986?from_cn_redirect=1">DDoS Protection Capacity Description</a>.</p> 
     * @return ProtectionLevel <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection, available only when the current root account has subscribed to any protection capacity add-on.</li></ul><p>Available protection levels vary by subscription plan, and the types of protected resources and protection capacity that can be connected also vary accordingly. For details, see <a href="https://www.tencentcloud.com/document/product/297/137986?from_cn_redirect=1">DDoS Protection Capacity Description</a>.</p>
     */
    public String getProtectionLevel() {
        return this.ProtectionLevel;
    }

    /**
     * Set <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection, available only when the current root account has subscribed to any protection capacity add-on.</li></ul><p>Available protection levels vary by subscription plan, and the types of protected resources and protection capacity that can be connected also vary accordingly. For details, see <a href="https://www.tencentcloud.com/document/product/297/137986?from_cn_redirect=1">DDoS Protection Capacity Description</a>.</p>
     * @param ProtectionLevel <p>Protection level of the protection instance.</p><p>Valid values:</p><ul><li>advanced: Advanced protection;</li><li>ultimate: Ultimate protection, available only when the current root account has subscribed to any protection capacity add-on.</li></ul><p>Available protection levels vary by subscription plan, and the types of protected resources and protection capacity that can be connected also vary accordingly. For details, see <a href="https://www.tencentcloud.com/document/product/297/137986?from_cn_redirect=1">DDoS Protection Capacity Description</a>.</p>
     */
    public void setProtectionLevel(String ProtectionLevel) {
        this.ProtectionLevel = ProtectionLevel;
    }

    /**
     * Get <p>Tag. It is used for permission control and cost allocation of protection instances.<p>You need to first create the corresponding tag in the <a href="https://console.tencentcloud.com/tag/taglist">Tag Console</a> before you can pass in the tag key and tag value here.</p></p> 
     * @return Tags <p>Tag. It is used for permission control and cost allocation of protection instances.<p>You need to first create the corresponding tag in the <a href="https://console.tencentcloud.com/tag/taglist">Tag Console</a> before you can pass in the tag key and tag value here.</p></p>
     */
    public TagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Tag. It is used for permission control and cost allocation of protection instances.<p>You need to first create the corresponding tag in the <a href="https://console.tencentcloud.com/tag/taglist">Tag Console</a> before you can pass in the tag key and tag value here.</p></p>
     * @param Tags <p>Tag. It is used for permission control and cost allocation of protection instances.<p>You need to first create the corresponding tag in the <a href="https://console.tencentcloud.com/tag/taglist">Tag Console</a> before you can pass in the tag key and tag value here.</p></p>
     */
    public void setTags(TagInfo [] Tags) {
        this.Tags = Tags;
    }

    public CreateProtectionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateProtectionRequest(CreateProtectionRequest source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ProtectionLevel != null) {
            this.ProtectionLevel = new String(source.ProtectionLevel);
        }
        if (source.Tags != null) {
            this.Tags = new TagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagInfo(source.Tags[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ProtectionLevel", this.ProtectionLevel);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);

    }
}

