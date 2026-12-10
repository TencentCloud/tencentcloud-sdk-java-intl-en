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

public class HighlightingInfo extends AbstractModel {

    /**
    * <p>Asset name.</p>
    */
    @SerializedName("AssetName")
    @Expose
    private String AssetName;

    /**
    * <p>Asset full name.</p>
    */
    @SerializedName("FullName")
    @Expose
    private String FullName;

    /**
    * <p>Description.</p>
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
    * <p>Code snippet.</p>
    */
    @SerializedName("CodeFragments")
    @Expose
    private Fragment [] CodeFragments;

    /**
    * <p>Text snippet.</p>
    */
    @SerializedName("TextFragments")
    @Expose
    private Fragment [] TextFragments;

    /**
    * <p>Tag (deprecated).</p>
    */
    @SerializedName("Tags")
    @Expose
    private TagInfo [] Tags;

    /**
    * <p>Tag.</p>
    */
    @SerializedName("TagFragments")
    @Expose
    private TagInfo [] TagFragments;

    /**
    * <p>List of alias highlight snippets. Use case: When an asset alias matches a keyword, highlight snippets with <em></em> tags are returned for frontend rendering.</p>
    */
    @SerializedName("AliasFragments")
    @Expose
    private String [] AliasFragments;

    /**
     * Get <p>Asset name.</p> 
     * @return AssetName <p>Asset name.</p>
     */
    public String getAssetName() {
        return this.AssetName;
    }

    /**
     * Set <p>Asset name.</p>
     * @param AssetName <p>Asset name.</p>
     */
    public void setAssetName(String AssetName) {
        this.AssetName = AssetName;
    }

    /**
     * Get <p>Asset full name.</p> 
     * @return FullName <p>Asset full name.</p>
     */
    public String getFullName() {
        return this.FullName;
    }

    /**
     * Set <p>Asset full name.</p>
     * @param FullName <p>Asset full name.</p>
     */
    public void setFullName(String FullName) {
        this.FullName = FullName;
    }

    /**
     * Get <p>Description.</p> 
     * @return Comment <p>Description.</p>
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set <p>Description.</p>
     * @param Comment <p>Description.</p>
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    /**
     * Get <p>Code snippet.</p> 
     * @return CodeFragments <p>Code snippet.</p>
     */
    public Fragment [] getCodeFragments() {
        return this.CodeFragments;
    }

    /**
     * Set <p>Code snippet.</p>
     * @param CodeFragments <p>Code snippet.</p>
     */
    public void setCodeFragments(Fragment [] CodeFragments) {
        this.CodeFragments = CodeFragments;
    }

    /**
     * Get <p>Text snippet.</p> 
     * @return TextFragments <p>Text snippet.</p>
     */
    public Fragment [] getTextFragments() {
        return this.TextFragments;
    }

    /**
     * Set <p>Text snippet.</p>
     * @param TextFragments <p>Text snippet.</p>
     */
    public void setTextFragments(Fragment [] TextFragments) {
        this.TextFragments = TextFragments;
    }

    /**
     * Get <p>Tag (deprecated).</p> 
     * @return Tags <p>Tag (deprecated).</p>
     */
    public TagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>Tag (deprecated).</p>
     * @param Tags <p>Tag (deprecated).</p>
     */
    public void setTags(TagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>Tag.</p> 
     * @return TagFragments <p>Tag.</p>
     */
    public TagInfo [] getTagFragments() {
        return this.TagFragments;
    }

    /**
     * Set <p>Tag.</p>
     * @param TagFragments <p>Tag.</p>
     */
    public void setTagFragments(TagInfo [] TagFragments) {
        this.TagFragments = TagFragments;
    }

    /**
     * Get <p>List of alias highlight snippets. Use case: When an asset alias matches a keyword, highlight snippets with <em></em> tags are returned for frontend rendering.</p> 
     * @return AliasFragments <p>List of alias highlight snippets. Use case: When an asset alias matches a keyword, highlight snippets with <em></em> tags are returned for frontend rendering.</p>
     */
    public String [] getAliasFragments() {
        return this.AliasFragments;
    }

    /**
     * Set <p>List of alias highlight snippets. Use case: When an asset alias matches a keyword, highlight snippets with <em></em> tags are returned for frontend rendering.</p>
     * @param AliasFragments <p>List of alias highlight snippets. Use case: When an asset alias matches a keyword, highlight snippets with <em></em> tags are returned for frontend rendering.</p>
     */
    public void setAliasFragments(String [] AliasFragments) {
        this.AliasFragments = AliasFragments;
    }

    public HighlightingInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public HighlightingInfo(HighlightingInfo source) {
        if (source.AssetName != null) {
            this.AssetName = new String(source.AssetName);
        }
        if (source.FullName != null) {
            this.FullName = new String(source.FullName);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
        if (source.CodeFragments != null) {
            this.CodeFragments = new Fragment[source.CodeFragments.length];
            for (int i = 0; i < source.CodeFragments.length; i++) {
                this.CodeFragments[i] = new Fragment(source.CodeFragments[i]);
            }
        }
        if (source.TextFragments != null) {
            this.TextFragments = new Fragment[source.TextFragments.length];
            for (int i = 0; i < source.TextFragments.length; i++) {
                this.TextFragments[i] = new Fragment(source.TextFragments[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new TagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagInfo(source.Tags[i]);
            }
        }
        if (source.TagFragments != null) {
            this.TagFragments = new TagInfo[source.TagFragments.length];
            for (int i = 0; i < source.TagFragments.length; i++) {
                this.TagFragments[i] = new TagInfo(source.TagFragments[i]);
            }
        }
        if (source.AliasFragments != null) {
            this.AliasFragments = new String[source.AliasFragments.length];
            for (int i = 0; i < source.AliasFragments.length; i++) {
                this.AliasFragments[i] = new String(source.AliasFragments[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AssetName", this.AssetName);
        this.setParamSimple(map, prefix + "FullName", this.FullName);
        this.setParamSimple(map, prefix + "Comment", this.Comment);
        this.setParamArrayObj(map, prefix + "CodeFragments.", this.CodeFragments);
        this.setParamArrayObj(map, prefix + "TextFragments.", this.TextFragments);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "TagFragments.", this.TagFragments);
        this.setParamArraySimple(map, prefix + "AliasFragments.", this.AliasFragments);

    }
}

