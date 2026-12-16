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

public class UserHostPrivilege extends AbstractModel {

    /**
    * <p>Authorized user.</p>
    */
    @SerializedName("DbUserName")
    @Expose
    private String DbUserName;

    /**
    * <p>Client ip.</p>
    */
    @SerializedName("DbHost")
    @Expose
    private String DbHost;

    /**
    * <p>User permission.</p>
    */
    @SerializedName("DbPrivilege")
    @Expose
    private String DbPrivilege;

    /**
    * <p>List of permission details.</p>
    */
    @SerializedName("PrivilegeList")
    @Expose
    private String [] PrivilegeList;

    /**
     * Get <p>Authorized user.</p> 
     * @return DbUserName <p>Authorized user.</p>
     */
    public String getDbUserName() {
        return this.DbUserName;
    }

    /**
     * Set <p>Authorized user.</p>
     * @param DbUserName <p>Authorized user.</p>
     */
    public void setDbUserName(String DbUserName) {
        this.DbUserName = DbUserName;
    }

    /**
     * Get <p>Client ip.</p> 
     * @return DbHost <p>Client ip.</p>
     */
    public String getDbHost() {
        return this.DbHost;
    }

    /**
     * Set <p>Client ip.</p>
     * @param DbHost <p>Client ip.</p>
     */
    public void setDbHost(String DbHost) {
        this.DbHost = DbHost;
    }

    /**
     * Get <p>User permission.</p> 
     * @return DbPrivilege <p>User permission.</p>
     */
    public String getDbPrivilege() {
        return this.DbPrivilege;
    }

    /**
     * Set <p>User permission.</p>
     * @param DbPrivilege <p>User permission.</p>
     */
    public void setDbPrivilege(String DbPrivilege) {
        this.DbPrivilege = DbPrivilege;
    }

    /**
     * Get <p>List of permission details.</p> 
     * @return PrivilegeList <p>List of permission details.</p>
     */
    public String [] getPrivilegeList() {
        return this.PrivilegeList;
    }

    /**
     * Set <p>List of permission details.</p>
     * @param PrivilegeList <p>List of permission details.</p>
     */
    public void setPrivilegeList(String [] PrivilegeList) {
        this.PrivilegeList = PrivilegeList;
    }

    public UserHostPrivilege() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UserHostPrivilege(UserHostPrivilege source) {
        if (source.DbUserName != null) {
            this.DbUserName = new String(source.DbUserName);
        }
        if (source.DbHost != null) {
            this.DbHost = new String(source.DbHost);
        }
        if (source.DbPrivilege != null) {
            this.DbPrivilege = new String(source.DbPrivilege);
        }
        if (source.PrivilegeList != null) {
            this.PrivilegeList = new String[source.PrivilegeList.length];
            for (int i = 0; i < source.PrivilegeList.length; i++) {
                this.PrivilegeList[i] = new String(source.PrivilegeList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DbUserName", this.DbUserName);
        this.setParamSimple(map, prefix + "DbHost", this.DbHost);
        this.setParamSimple(map, prefix + "DbPrivilege", this.DbPrivilege);
        this.setParamArraySimple(map, prefix + "PrivilegeList.", this.PrivilegeList);

    }
}

