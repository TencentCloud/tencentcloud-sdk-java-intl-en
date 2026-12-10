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

public class Fragment extends AbstractModel {

    /**
    * Field name.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Field type
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * Table field description.
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * Snippet content.
    */
    @SerializedName("Content")
    @Expose
    private String Content;

    /**
    * Snippet language.
    */
    @SerializedName("Lang")
    @Expose
    private String Lang;

    /**
     * Get Field name. 
     * @return Name Field name.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Field name.
     * @param Name Field name.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Field type 
     * @return Type Field type
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set Field type
     * @param Type Field type
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get Table field description. 
     * @return Comment Table field description.
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set Table field description.
     * @param Comment Table field description.
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get Snippet content. 
     * @return Content Snippet content.
     */
    public String getContent() {
        return this.Content;
    }

    /**
     * Set Snippet content.
     * @param Content Snippet content.
     */
    public void setContent(String Content) {
        this.Content = Content;
    }

    /**
     * Get Snippet language. 
     * @return Lang Snippet language.
     */
    public String getLang() {
        return this.Lang;
    }

    /**
     * Set Snippet language.
     * @param Lang Snippet language.
     */
    public void setLang(String Lang) {
        this.Lang = Lang;
    }

    public Fragment() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Fragment(Fragment source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.Content != null) {
            this.Content = new String(source.Content);
        }
        if (source.Lang != null) {
            this.Lang = new String(source.Lang);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamSimple(map, prefix + "Content", this.Content);
        this.setParamSimple(map, prefix + "Lang", this.Lang);

    }
}

