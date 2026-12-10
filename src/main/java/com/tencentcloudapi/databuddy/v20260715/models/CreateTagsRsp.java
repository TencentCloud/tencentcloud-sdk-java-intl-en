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

public class CreateTagsRsp extends AbstractModel {

    /**
    * Response message
    */
    @SerializedName("Message")
    @Expose
    private String Message;

    /**
    * List of IDs of successfully created tags
    */
    @SerializedName("TagIds")
    @Expose
    private String [] TagIds;

    /**
    * List of associations between tags and tag values
    */
    @SerializedName("Tags")
    @Expose
    private TagIdRelation [] Tags;

    /**
    * Creation result of each tag (in the same order as the requested Tags[])
    */
    @SerializedName("Items")
    @Expose
    private CreateTagResultItem [] Items;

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
     * Get List of IDs of successfully created tags 
     * @return TagIds List of IDs of successfully created tags
     */
    public String [] getTagIds() {
        return this.TagIds;
    }

    /**
     * Set List of IDs of successfully created tags
     * @param TagIds List of IDs of successfully created tags
     */
    public void setTagIds(String [] TagIds) {
        this.TagIds = TagIds;
    }

    /**
     * Get List of associations between tags and tag values 
     * @return Tags List of associations between tags and tag values
     */
    public TagIdRelation [] getTags() {
        return this.Tags;
    }

    /**
     * Set List of associations between tags and tag values
     * @param Tags List of associations between tags and tag values
     */
    public void setTags(TagIdRelation [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get Creation result of each tag (in the same order as the requested Tags[]) 
     * @return Items Creation result of each tag (in the same order as the requested Tags[])
     */
    public CreateTagResultItem [] getItems() {
        return this.Items;
    }

    /**
     * Set Creation result of each tag (in the same order as the requested Tags[])
     * @param Items Creation result of each tag (in the same order as the requested Tags[])
     */
    public void setItems(CreateTagResultItem [] Items) {
        this.Items = Items;
    }

    public CreateTagsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateTagsRsp(CreateTagsRsp source) {
        if (source.Message != null) {
            this.Message = new String(source.Message);
        }
        if (source.TagIds != null) {
            this.TagIds = new String[source.TagIds.length];
            for (int i = 0; i < source.TagIds.length; i++) {
                this.TagIds[i] = new String(source.TagIds[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new TagIdRelation[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagIdRelation(source.Tags[i]);
            }
        }
        if (source.Items != null) {
            this.Items = new CreateTagResultItem[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new CreateTagResultItem(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Message", this.Message);
        this.setParamArraySimple(map, prefix + "TagIds.", this.TagIds);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}

