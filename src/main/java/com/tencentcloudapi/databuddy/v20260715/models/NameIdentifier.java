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

public class NameIdentifier extends AbstractModel {

    /**
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Namespace.</p>
    */
    @SerializedName("Namespace")
    @Expose
    private String [] Namespace;

    /**
    * <p>Metadata source. Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). The response body always returns the specific source value, and CATALOG_SOURCE_ALL is not returned.</p>
    */
    @SerializedName("CatalogSource")
    @Expose
    private String CatalogSource;

    /**
    * <p>TCLAKE Catalog values: 0 (registering), 1 (pending test), 2 (connected), 3 (connection failed), 4 (deleting), and 5 (deleted). <br>SETATS Catalog values: Creating=30, Available=31, Deleted=32, Scaling=33, Isolated=34, Failed=35, and unknown=0.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * Data source connection ID. It is returned only when the source is CONNECTION.
    */
    @SerializedName("ConnectionId")
    @Expose
    private String ConnectionId;

    /**
    * Data source connection name. It is returned only when CatalogSource=CONNECTION.
    */
    @SerializedName("ConnectionName")
    @Expose
    private String ConnectionName;

    /**
     * Get <p>Name.</p> 
     * @return Name <p>Name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Name.</p>
     * @param Name <p>Name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Namespace.</p> 
     * @return Namespace <p>Namespace.</p>
     */
    public String [] getNamespace() {
        return this.Namespace;
    }

    /**
     * Set <p>Namespace.</p>
     * @param Namespace <p>Namespace.</p>
     */
    public void setNamespace(String [] Namespace) {
        this.Namespace = Namespace;
    }

    /**
     * Get <p>Metadata source. Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). The response body always returns the specific source value, and CATALOG_SOURCE_ALL is not returned.</p> 
     * @return CatalogSource <p>Metadata source. Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). The response body always returns the specific source value, and CATALOG_SOURCE_ALL is not returned.</p>
     */
    public String getCatalogSource() {
        return this.CatalogSource;
    }

    /**
     * Set <p>Metadata source. Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). The response body always returns the specific source value, and CATALOG_SOURCE_ALL is not returned.</p>
     * @param CatalogSource <p>Metadata source. Valid values: METALAKE (professional edition tclake), CONNECTION (analysis edition Linked Catalog), and SETATS (Setats metadata). The response body always returns the specific source value, and CATALOG_SOURCE_ALL is not returned.</p>
     */
    public void setCatalogSource(String CatalogSource) {
        this.CatalogSource = CatalogSource;
    }

    /**
     * Get <p>TCLAKE Catalog values: 0 (registering), 1 (pending test), 2 (connected), 3 (connection failed), 4 (deleting), and 5 (deleted). <br>SETATS Catalog values: Creating=30, Available=31, Deleted=32, Scaling=33, Isolated=34, Failed=35, and unknown=0.</p> 
     * @return Status <p>TCLAKE Catalog values: 0 (registering), 1 (pending test), 2 (connected), 3 (connection failed), 4 (deleting), and 5 (deleted). <br>SETATS Catalog values: Creating=30, Available=31, Deleted=32, Scaling=33, Isolated=34, Failed=35, and unknown=0.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>TCLAKE Catalog values: 0 (registering), 1 (pending test), 2 (connected), 3 (connection failed), 4 (deleting), and 5 (deleted). <br>SETATS Catalog values: Creating=30, Available=31, Deleted=32, Scaling=33, Isolated=34, Failed=35, and unknown=0.</p>
     * @param Status <p>TCLAKE Catalog values: 0 (registering), 1 (pending test), 2 (connected), 3 (connection failed), 4 (deleting), and 5 (deleted). <br>SETATS Catalog values: Creating=30, Available=31, Deleted=32, Scaling=33, Isolated=34, Failed=35, and unknown=0.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get Data source connection ID. It is returned only when the source is CONNECTION. 
     * @return ConnectionId Data source connection ID. It is returned only when the source is CONNECTION.
     */
    public String getConnectionId() {
        return this.ConnectionId;
    }

    /**
     * Set Data source connection ID. It is returned only when the source is CONNECTION.
     * @param ConnectionId Data source connection ID. It is returned only when the source is CONNECTION.
     */
    public void setConnectionId(String ConnectionId) {
        this.ConnectionId = ConnectionId;
    }

    /**
     * Get Data source connection name. It is returned only when CatalogSource=CONNECTION. 
     * @return ConnectionName Data source connection name. It is returned only when CatalogSource=CONNECTION.
     */
    public String getConnectionName() {
        return this.ConnectionName;
    }

    /**
     * Set Data source connection name. It is returned only when CatalogSource=CONNECTION.
     * @param ConnectionName Data source connection name. It is returned only when CatalogSource=CONNECTION.
     */
    public void setConnectionName(String ConnectionName) {
        this.ConnectionName = ConnectionName;
    }

    public NameIdentifier() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public NameIdentifier(NameIdentifier source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Namespace != null) {
            this.Namespace = new String[source.Namespace.length];
            for (int i = 0; i < source.Namespace.length; i++) {
                this.Namespace[i] = new String(source.Namespace[i]);
            }
        }
        if (source.CatalogSource != null) {
            this.CatalogSource = new String(source.CatalogSource);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ConnectionId != null) {
            this.ConnectionId = new String(source.ConnectionId);
        }
        if (source.ConnectionName != null) {
            this.ConnectionName = new String(source.ConnectionName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArraySimple(map, prefix + "Namespace.", this.Namespace);
        this.setParamSimple(map, prefix + "CatalogSource", this.CatalogSource);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ConnectionId", this.ConnectionId);
        this.setParamSimple(map, prefix + "ConnectionName", this.ConnectionName);

    }
}

