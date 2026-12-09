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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TenantTokenData extends AbstractModel {

    /**
    * <p>Token ID</p>
    */
    @SerializedName("TokenId")
    @Expose
    private String TokenId;

    /**
    * <p>Token in plaintext. The CLI in the sandbox uses it to call the Token gateway.</p>
    */
    @SerializedName("Token")
    @Expose
    private String Token;

    /**
    * <p>Token name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Token type. It is always tenant.</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Last active time, in Unix seconds. It is empty if never used.</p>
    */
    @SerializedName("Active")
    @Expose
    private Long Active;

    /**
    * <p>Expiration time, in Unix seconds.</p>
    */
    @SerializedName("Expired")
    @Expose
    private Long Expired;

    /**
    * <p>Creation time.</p>
    */
    @SerializedName("CreatedOn")
    @Expose
    private String CreatedOn;

    /**
     * Get <p>Token ID</p> 
     * @return TokenId <p>Token ID</p>
     */
    public String getTokenId() {
        return this.TokenId;
    }

    /**
     * Set <p>Token ID</p>
     * @param TokenId <p>Token ID</p>
     */
    public void setTokenId(String TokenId) {
        this.TokenId = TokenId;
    }

    /**
     * Get <p>Token in plaintext. The CLI in the sandbox uses it to call the Token gateway.</p> 
     * @return Token <p>Token in plaintext. The CLI in the sandbox uses it to call the Token gateway.</p>
     */
    public String getToken() {
        return this.Token;
    }

    /**
     * Set <p>Token in plaintext. The CLI in the sandbox uses it to call the Token gateway.</p>
     * @param Token <p>Token in plaintext. The CLI in the sandbox uses it to call the Token gateway.</p>
     */
    public void setToken(String Token) {
        this.Token = Token;
    }

    /**
     * Get <p>Token name.</p> 
     * @return Name <p>Token name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Token name.</p>
     * @param Name <p>Token name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Token type. It is always tenant.</p> 
     * @return Type <p>Token type. It is always tenant.</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Token type. It is always tenant.</p>
     * @param Type <p>Token type. It is always tenant.</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Last active time, in Unix seconds. It is empty if never used.</p> 
     * @return Active <p>Last active time, in Unix seconds. It is empty if never used.</p>
     */
    public Long getActive() {
        return this.Active;
    }

    /**
     * Set <p>Last active time, in Unix seconds. It is empty if never used.</p>
     * @param Active <p>Last active time, in Unix seconds. It is empty if never used.</p>
     */
    public void setActive(Long Active) {
        this.Active = Active;
    }

    /**
     * Get <p>Expiration time, in Unix seconds.</p> 
     * @return Expired <p>Expiration time, in Unix seconds.</p>
     */
    public Long getExpired() {
        return this.Expired;
    }

    /**
     * Set <p>Expiration time, in Unix seconds.</p>
     * @param Expired <p>Expiration time, in Unix seconds.</p>
     */
    public void setExpired(Long Expired) {
        this.Expired = Expired;
    }

    /**
     * Get <p>Creation time.</p> 
     * @return CreatedOn <p>Creation time.</p>
     */
    public String getCreatedOn() {
        return this.CreatedOn;
    }

    /**
     * Set <p>Creation time.</p>
     * @param CreatedOn <p>Creation time.</p>
     */
    public void setCreatedOn(String CreatedOn) {
        this.CreatedOn = CreatedOn;
    }

    public TenantTokenData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TenantTokenData(TenantTokenData source) {
        if (source.TokenId != null) {
            this.TokenId = new String(source.TokenId);
        }
        if (source.Token != null) {
            this.Token = new String(source.Token);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Active != null) {
            this.Active = new Long(source.Active);
        }
        if (source.Expired != null) {
            this.Expired = new Long(source.Expired);
        }
        if (source.CreatedOn != null) {
            this.CreatedOn = new String(source.CreatedOn);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TokenId", this.TokenId);
        this.setParamSimple(map, prefix + "Token", this.Token);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Active", this.Active);
        this.setParamSimple(map, prefix + "Expired", this.Expired);
        this.setParamSimple(map, prefix + "CreatedOn", this.CreatedOn);

    }
}

