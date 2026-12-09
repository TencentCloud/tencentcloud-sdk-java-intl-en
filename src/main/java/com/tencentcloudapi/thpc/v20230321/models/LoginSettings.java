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
package com.tencentcloudapi.thpc.v20230321.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class LoginSettings extends AbstractModel {

    /**
    * Instance login password. Password complexity requirements vary with the operating system type, as detailed below: <br><li>For Linux instances, the password must be 8 to 30 characters long and contain at least two of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? / ].</li><br><li>For Windows instances, the password must be 12 to 30 characters long and contain at least three of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? /].</li><br><br>If this parameter is not specified, the system randomly generates a password and sends it to the user via internal message.
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * Instance login key
    */
    @SerializedName("KeyIds")
    @Expose
    private String [] KeyIds;

    /**
     * Get Instance login password. Password complexity requirements vary with the operating system type, as detailed below: <br><li>For Linux instances, the password must be 8 to 30 characters long and contain at least two of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? / ].</li><br><li>For Windows instances, the password must be 12 to 30 characters long and contain at least three of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? /].</li><br><br>If this parameter is not specified, the system randomly generates a password and sends it to the user via internal message. 
     * @return Password Instance login password. Password complexity requirements vary with the operating system type, as detailed below: <br><li>For Linux instances, the password must be 8 to 30 characters long and contain at least two of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? / ].</li><br><li>For Windows instances, the password must be 12 to 30 characters long and contain at least three of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? /].</li><br><br>If this parameter is not specified, the system randomly generates a password and sends it to the user via internal message.
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set Instance login password. Password complexity requirements vary with the operating system type, as detailed below: <br><li>For Linux instances, the password must be 8 to 30 characters long and contain at least two of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? / ].</li><br><li>For Windows instances, the password must be 12 to 30 characters long and contain at least three of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? /].</li><br><br>If this parameter is not specified, the system randomly generates a password and sends it to the user via internal message.
     * @param Password Instance login password. Password complexity requirements vary with the operating system type, as detailed below: <br><li>For Linux instances, the password must be 8 to 30 characters long and contain at least two of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? / ].</li><br><li>For Windows instances, the password must be 12 to 30 characters long and contain at least three of the following types: lowercase letters [a-z], uppercase letters [A-Z], digits [0-9], and special characters [( ) ` ~ ! @ # $ % ^ & * - + = | { } [ ] : ; ' , . ? /].</li><br><br>If this parameter is not specified, the system randomly generates a password and sends it to the user via internal message.
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get Instance login key 
     * @return KeyIds Instance login key
     */
    public String [] getKeyIds() {
        return this.KeyIds;
    }

    /**
     * Set Instance login key
     * @param KeyIds Instance login key
     */
    public void setKeyIds(String [] KeyIds) {
        this.KeyIds = KeyIds;
    }

    public LoginSettings() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LoginSettings(LoginSettings source) {
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.KeyIds != null) {
            this.KeyIds = new String[source.KeyIds.length];
            for (int i = 0; i < source.KeyIds.length; i++) {
                this.KeyIds[i] = new String(source.KeyIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamArraySimple(map, prefix + "KeyIds.", this.KeyIds);

    }
}

