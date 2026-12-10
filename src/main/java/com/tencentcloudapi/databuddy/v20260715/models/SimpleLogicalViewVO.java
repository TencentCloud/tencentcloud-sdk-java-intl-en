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

public class SimpleLogicalViewVO extends AbstractModel {

    /**
    * <p>Logical view ID.</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>Logical view name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Logical view description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
     * Get <p>Logical view ID.</p> 
     * @return Id <p>Logical view ID.</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>Logical view ID.</p>
     * @param Id <p>Logical view ID.</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Logical view name.</p> 
     * @return Name <p>Logical view name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Logical view name.</p>
     * @param Name <p>Logical view name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Logical view description.</p> 
     * @return Description <p>Logical view description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Logical view description.</p>
     * @param Description <p>Logical view description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    public SimpleLogicalViewVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SimpleLogicalViewVO(SimpleLogicalViewVO source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);

    }
}

