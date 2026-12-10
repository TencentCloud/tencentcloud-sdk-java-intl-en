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

public class Highlighting extends AbstractModel {

    /**
    * Name.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Description.
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * Fragment.
    */
    @SerializedName("TextFragments")
    @Expose
    private Fragment [] TextFragments;

    /**
     * Get Name. 
     * @return Name Name.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Name.
     * @param Name Name.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Description. 
     * @return Comment Description.
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set Description.
     * @param Comment Description.
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get Fragment. 
     * @return TextFragments Fragment.
     */
    public Fragment [] getTextFragments() {
        return this.TextFragments;
    }

    /**
     * Set Fragment.
     * @param TextFragments Fragment.
     */
    public void setTextFragments(Fragment [] TextFragments) {
        this.TextFragments = TextFragments;
    }

    public Highlighting() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Highlighting(Highlighting source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.TextFragments != null) {
            this.TextFragments = new Fragment[source.TextFragments.length];
            for (int i = 0; i < source.TextFragments.length; i++) {
                this.TextFragments[i] = new Fragment(source.TextFragments[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamArrayObj(map, prefix + "TextFragments.", this.TextFragments);

    }
}

