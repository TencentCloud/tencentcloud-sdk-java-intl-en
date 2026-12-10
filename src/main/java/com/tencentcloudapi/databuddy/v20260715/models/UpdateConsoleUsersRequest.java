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

public class UpdateConsoleUsersRequest extends AbstractModel {

    /**
    * <p>List of user UINs. A maximum of 100 UINs can be specified at a time.</p>
    */
    @SerializedName("UserUins")
    @Expose
    private String [] UserUins;

    /**
    * <p>List of role IDs</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul><p>Can be obtained through the ListConsoleRoles API.</p>
    */
    @SerializedName("RoleIds")
    @Expose
    private String [] RoleIds;

    /**
     * Get <p>List of user UINs. A maximum of 100 UINs can be specified at a time.</p> 
     * @return UserUins <p>List of user UINs. A maximum of 100 UINs can be specified at a time.</p>
     */
    public String [] getUserUins() {
        return this.UserUins;
    }

    /**
     * Set <p>List of user UINs. A maximum of 100 UINs can be specified at a time.</p>
     * @param UserUins <p>List of user UINs. A maximum of 100 UINs can be specified at a time.</p>
     */
    public void setUserUins(String [] UserUins) {
        this.UserUins = UserUins;
    }

    /**
     * Get <p>List of role IDs</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul><p>Can be obtained through the ListConsoleRoles API.</p> 
     * @return RoleIds <p>List of role IDs</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul><p>Can be obtained through the ListConsoleRoles API.</p>
     */
    public String [] getRoleIds() {
        return this.RoleIds;
    }

    /**
     * Set <p>List of role IDs</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul><p>Can be obtained through the ListConsoleRoles API.</p>
     * @param RoleIds <p>List of role IDs</p><p>Valid values:</p><ul><li>2001: Console administrator</li><li>2002: Console member</li></ul><p>Can be obtained through the ListConsoleRoles API.</p>
     */
    public void setRoleIds(String [] RoleIds) {
        this.RoleIds = RoleIds;
    }

    public UpdateConsoleUsersRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateConsoleUsersRequest(UpdateConsoleUsersRequest source) {
        if (source.UserUins != null) {
            this.UserUins = new String[source.UserUins.length];
            for (int i = 0; i < source.UserUins.length; i++) {
                this.UserUins[i] = new String(source.UserUins[i]);
            }
        }
        if (source.RoleIds != null) {
            this.RoleIds = new String[source.RoleIds.length];
            for (int i = 0; i < source.RoleIds.length; i++) {
                this.RoleIds[i] = new String(source.RoleIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "UserUins.", this.UserUins);
        this.setParamArraySimple(map, prefix + "RoleIds.", this.RoleIds);

    }
}

