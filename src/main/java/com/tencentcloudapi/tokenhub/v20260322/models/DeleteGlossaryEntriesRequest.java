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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DeleteGlossaryEntriesRequest extends AbstractModel {

    /**
    * Termbase ID. You can obtain it through the DescribeGlossaries API.
    */
    @SerializedName("GlossaryId")
    @Expose
    private String GlossaryId;

    /**
    * Terminology entry list to be deleted. Up to 200 at a time.
    */
    @SerializedName("Entries")
    @Expose
    private DeleteGlossaryEntryInput [] Entries;

    /**
     * Get Termbase ID. You can obtain it through the DescribeGlossaries API. 
     * @return GlossaryId Termbase ID. You can obtain it through the DescribeGlossaries API.
     */
    public String getGlossaryId() {
        return this.GlossaryId;
    }

    /**
     * Set Termbase ID. You can obtain it through the DescribeGlossaries API.
     * @param GlossaryId Termbase ID. You can obtain it through the DescribeGlossaries API.
     */
    public void setGlossaryId(String GlossaryId) {
        this.GlossaryId = GlossaryId;
    }

    /**
     * Get Terminology entry list to be deleted. Up to 200 at a time. 
     * @return Entries Terminology entry list to be deleted. Up to 200 at a time.
     */
    public DeleteGlossaryEntryInput [] getEntries() {
        return this.Entries;
    }

    /**
     * Set Terminology entry list to be deleted. Up to 200 at a time.
     * @param Entries Terminology entry list to be deleted. Up to 200 at a time.
     */
    public void setEntries(DeleteGlossaryEntryInput [] Entries) {
        this.Entries = Entries;
    }

    public DeleteGlossaryEntriesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteGlossaryEntriesRequest(DeleteGlossaryEntriesRequest source) {
        if (source.GlossaryId != null) {
            this.GlossaryId = new String(source.GlossaryId);
        }
        if (source.Entries != null) {
            this.Entries = new DeleteGlossaryEntryInput[source.Entries.length];
            for (int i = 0; i < source.Entries.length; i++) {
                this.Entries[i] = new DeleteGlossaryEntryInput(source.Entries[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GlossaryId", this.GlossaryId);
        this.setParamArrayObj(map, prefix + "Entries.", this.Entries);

    }
}

