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

public class ListPartition extends AbstractModel {

    /**
    * Partition name
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Partition list
    */
    @SerializedName("List")
    @Expose
    private Literal [] List;

    /**
    * Attribute.
    */
    @SerializedName("Properties")
    @Expose
    private KVPair [] Properties;

    /**
     * Get Partition name 
     * @return Name Partition name
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Partition name
     * @param Name Partition name
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Partition list 
     * @return List Partition list
     */
    public Literal [] getList() {
        return this.List;
    }

    /**
     * Set Partition list
     * @param List Partition list
     */
    public void setList(Literal [] List) {
        this.List = List;
    }

    /**
     * Get Attribute. 
     * @return Properties Attribute.
     */
    public KVPair [] getProperties() {
        return this.Properties;
    }

    /**
     * Set Attribute.
     * @param Properties Attribute.
     */
    public void setProperties(KVPair [] Properties) {
        this.Properties = Properties;
    }

    public ListPartition() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListPartition(ListPartition source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.List != null) {
            this.List = new Literal[source.List.length];
            for (int i = 0; i < source.List.length; i++) {
                this.List[i] = new Literal(source.List[i]);
            }
        }
        if (source.Properties != null) {
            this.Properties = new KVPair[source.Properties.length];
            for (int i = 0; i < source.Properties.length; i++) {
                this.Properties[i] = new KVPair(source.Properties[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArrayObj(map, prefix + "List.", this.List);
        this.setParamArrayObj(map, prefix + "Properties.", this.Properties);

    }
}

