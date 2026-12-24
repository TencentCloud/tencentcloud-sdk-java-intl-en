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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWRedisConfig extends AbstractModel {

    /**
    * <p>Host</p>
    */
    @SerializedName("Host")
    @Expose
    private String Host;

    /**
    * <p>Port.</p>
    */
    @SerializedName("Port")
    @Expose
    private Long Port;

    /**
    * <p>Username.</p>
    */
    @SerializedName("Username")
    @Expose
    private String Username;

    /**
    * <p>Password.</p>
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * <p>Redis configuration ID.</p>
    */
    @SerializedName("RedisConfigId")
    @Expose
    private String RedisConfigId;

    /**
    * <p>Redis deployment type, such as standalone or cluster.</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
     * Get <p>Host</p> 
     * @return Host <p>Host</p>
     */
    public String getHost() {
        return this.Host;
    }

    /**
     * Set <p>Host</p>
     * @param Host <p>Host</p>
     */
    public void setHost(String Host) {
        this.Host = Host;
    }

    /**
     * Get <p>Port.</p> 
     * @return Port <p>Port.</p>
     */
    public Long getPort() {
        return this.Port;
    }

    /**
     * Set <p>Port.</p>
     * @param Port <p>Port.</p>
     */
    public void setPort(Long Port) {
        this.Port = Port;
    }

    /**
     * Get <p>Username.</p> 
     * @return Username <p>Username.</p>
     */
    public String getUsername() {
        return this.Username;
    }

    /**
     * Set <p>Username.</p>
     * @param Username <p>Username.</p>
     */
    public void setUsername(String Username) {
        this.Username = Username;
    }

    /**
     * Get <p>Password.</p> 
     * @return Password <p>Password.</p>
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set <p>Password.</p>
     * @param Password <p>Password.</p>
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get <p>Redis configuration ID.</p> 
     * @return RedisConfigId <p>Redis configuration ID.</p>
     */
    public String getRedisConfigId() {
        return this.RedisConfigId;
    }

    /**
     * Set <p>Redis configuration ID.</p>
     * @param RedisConfigId <p>Redis configuration ID.</p>
     */
    public void setRedisConfigId(String RedisConfigId) {
        this.RedisConfigId = RedisConfigId;
    }

    /**
     * Get <p>Redis deployment type, such as standalone or cluster.</p> 
     * @return Type <p>Redis deployment type, such as standalone or cluster.</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Redis deployment type, such as standalone or cluster.</p>
     * @param Type <p>Redis deployment type, such as standalone or cluster.</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    public AIGWRedisConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWRedisConfig(AIGWRedisConfig source) {
        if (source.Host != null) {
            this.Host = new String(source.Host);
        }
        if (source.Port != null) {
            this.Port = new Long(source.Port);
        }
        if (source.Username != null) {
            this.Username = new String(source.Username);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.RedisConfigId != null) {
            this.RedisConfigId = new String(source.RedisConfigId);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Host", this.Host);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Username", this.Username);
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamSimple(map, prefix + "RedisConfigId", this.RedisConfigId);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

