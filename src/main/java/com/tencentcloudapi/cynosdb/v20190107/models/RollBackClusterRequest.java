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
package com.tencentcloudapi.cynosdb.v20190107.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class RollBackClusterRequest extends AbstractModel {

    /**
    * <p>Cluster ID.</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>Rollback policy. timeRollback: roll back by point in time; snapRollback: roll back by backup file.</p>
    */
    @SerializedName("RollbackStrategy")
    @Expose
    private String RollbackStrategy;

    /**
    * <p>Backup file ID.<br>Required when the rollback policy is snapRollback.</p>
    */
    @SerializedName("RollbackId")
    @Expose
    private Long RollbackId;

    /**
    * <p>Expected rollback time.<br>Required when the rollback policy is timeRollback.</p>
    */
    @SerializedName("ExpectTime")
    @Expose
    private String ExpectTime;

    /**
    * <p>Expected threshold (deprecated).</p>
    */
    @SerializedName("ExpectTimeThresh")
    @Expose
    private Long ExpectTimeThresh;

    /**
    * <p>List of databases to roll back</p>
    */
    @SerializedName("RollbackDatabases")
    @Expose
    private RollbackDatabase [] RollbackDatabases;

    /**
    * <p>List of database tables to roll back</p>
    */
    @SerializedName("RollbackTables")
    @Expose
    private RollbackTable [] RollbackTables;

    /**
    * <p>Rollback mode by point in time. full: normal; db: fast; table: ultra-fast. Default value: full.</p>
    */
    @SerializedName("RollbackMode")
    @Expose
    private String RollbackMode;

    /**
    * <p>Vault id</p>
    */
    @SerializedName("VaultId")
    @Expose
    private String VaultId;

    /**
     * Get <p>Cluster ID.</p> 
     * @return ClusterId <p>Cluster ID.</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>Cluster ID.</p>
     * @param ClusterId <p>Cluster ID.</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>Rollback policy. timeRollback: roll back by point in time; snapRollback: roll back by backup file.</p> 
     * @return RollbackStrategy <p>Rollback policy. timeRollback: roll back by point in time; snapRollback: roll back by backup file.</p>
     */
    public String getRollbackStrategy() {
        return this.RollbackStrategy;
    }

    /**
     * Set <p>Rollback policy. timeRollback: roll back by point in time; snapRollback: roll back by backup file.</p>
     * @param RollbackStrategy <p>Rollback policy. timeRollback: roll back by point in time; snapRollback: roll back by backup file.</p>
     */
    public void setRollbackStrategy(String RollbackStrategy) {
        this.RollbackStrategy = RollbackStrategy;
    }

    /**
     * Get <p>Backup file ID.<br>Required when the rollback policy is snapRollback.</p> 
     * @return RollbackId <p>Backup file ID.<br>Required when the rollback policy is snapRollback.</p>
     */
    public Long getRollbackId() {
        return this.RollbackId;
    }

    /**
     * Set <p>Backup file ID.<br>Required when the rollback policy is snapRollback.</p>
     * @param RollbackId <p>Backup file ID.<br>Required when the rollback policy is snapRollback.</p>
     */
    public void setRollbackId(Long RollbackId) {
        this.RollbackId = RollbackId;
    }

    /**
     * Get <p>Expected rollback time.<br>Required when the rollback policy is timeRollback.</p> 
     * @return ExpectTime <p>Expected rollback time.<br>Required when the rollback policy is timeRollback.</p>
     */
    public String getExpectTime() {
        return this.ExpectTime;
    }

    /**
     * Set <p>Expected rollback time.<br>Required when the rollback policy is timeRollback.</p>
     * @param ExpectTime <p>Expected rollback time.<br>Required when the rollback policy is timeRollback.</p>
     */
    public void setExpectTime(String ExpectTime) {
        this.ExpectTime = ExpectTime;
    }

    /**
     * Get <p>Expected threshold (deprecated).</p> 
     * @return ExpectTimeThresh <p>Expected threshold (deprecated).</p>
     */
    public Long getExpectTimeThresh() {
        return this.ExpectTimeThresh;
    }

    /**
     * Set <p>Expected threshold (deprecated).</p>
     * @param ExpectTimeThresh <p>Expected threshold (deprecated).</p>
     */
    public void setExpectTimeThresh(Long ExpectTimeThresh) {
        this.ExpectTimeThresh = ExpectTimeThresh;
    }

    /**
     * Get <p>List of databases to roll back</p> 
     * @return RollbackDatabases <p>List of databases to roll back</p>
     */
    public RollbackDatabase [] getRollbackDatabases() {
        return this.RollbackDatabases;
    }

    /**
     * Set <p>List of databases to roll back</p>
     * @param RollbackDatabases <p>List of databases to roll back</p>
     */
    public void setRollbackDatabases(RollbackDatabase [] RollbackDatabases) {
        this.RollbackDatabases = RollbackDatabases;
    }

    /**
     * Get <p>List of database tables to roll back</p> 
     * @return RollbackTables <p>List of database tables to roll back</p>
     */
    public RollbackTable [] getRollbackTables() {
        return this.RollbackTables;
    }

    /**
     * Set <p>List of database tables to roll back</p>
     * @param RollbackTables <p>List of database tables to roll back</p>
     */
    public void setRollbackTables(RollbackTable [] RollbackTables) {
        this.RollbackTables = RollbackTables;
    }

    /**
     * Get <p>Rollback mode by point in time. full: normal; db: fast; table: ultra-fast. Default value: full.</p> 
     * @return RollbackMode <p>Rollback mode by point in time. full: normal; db: fast; table: ultra-fast. Default value: full.</p>
     */
    public String getRollbackMode() {
        return this.RollbackMode;
    }

    /**
     * Set <p>Rollback mode by point in time. full: normal; db: fast; table: ultra-fast. Default value: full.</p>
     * @param RollbackMode <p>Rollback mode by point in time. full: normal; db: fast; table: ultra-fast. Default value: full.</p>
     */
    public void setRollbackMode(String RollbackMode) {
        this.RollbackMode = RollbackMode;
    }

    /**
     * Get <p>Vault id</p> 
     * @return VaultId <p>Vault id</p>
     */
    public String getVaultId() {
        return this.VaultId;
    }

    /**
     * Set <p>Vault id</p>
     * @param VaultId <p>Vault id</p>
     */
    public void setVaultId(String VaultId) {
        this.VaultId = VaultId;
    }

    public RollBackClusterRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RollBackClusterRequest(RollBackClusterRequest source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.RollbackStrategy != null) {
            this.RollbackStrategy = new String(source.RollbackStrategy);
        }
        if (source.RollbackId != null) {
            this.RollbackId = new Long(source.RollbackId);
        }
        if (source.ExpectTime != null) {
            this.ExpectTime = new String(source.ExpectTime);
        }
        if (source.ExpectTimeThresh != null) {
            this.ExpectTimeThresh = new Long(source.ExpectTimeThresh);
        }
        if (source.RollbackDatabases != null) {
            this.RollbackDatabases = new RollbackDatabase[source.RollbackDatabases.length];
            for (int i = 0; i < source.RollbackDatabases.length; i++) {
                this.RollbackDatabases[i] = new RollbackDatabase(source.RollbackDatabases[i]);
            }
        }
        if (source.RollbackTables != null) {
            this.RollbackTables = new RollbackTable[source.RollbackTables.length];
            for (int i = 0; i < source.RollbackTables.length; i++) {
                this.RollbackTables[i] = new RollbackTable(source.RollbackTables[i]);
            }
        }
        if (source.RollbackMode != null) {
            this.RollbackMode = new String(source.RollbackMode);
        }
        if (source.VaultId != null) {
            this.VaultId = new String(source.VaultId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "RollbackStrategy", this.RollbackStrategy);
        this.setParamSimple(map, prefix + "RollbackId", this.RollbackId);
        this.setParamSimple(map, prefix + "ExpectTime", this.ExpectTime);
        this.setParamSimple(map, prefix + "ExpectTimeThresh", this.ExpectTimeThresh);
        this.setParamArrayObj(map, prefix + "RollbackDatabases.", this.RollbackDatabases);
        this.setParamArrayObj(map, prefix + "RollbackTables.", this.RollbackTables);
        this.setParamSimple(map, prefix + "RollbackMode", this.RollbackMode);
        this.setParamSimple(map, prefix + "VaultId", this.VaultId);

    }
}

