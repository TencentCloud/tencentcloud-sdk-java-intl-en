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

public class CreateDatabaseRequest extends AbstractModel {

    /**
    * <p>Workspace ID, which must belong to the current account.</p><p>Makers site ID. The site guard uses it to confirm that the site belongs to the current account.</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>Database name, 1–31 characters, starting with a lowercase letter, containing only lowercase letters, digits, or underscores, and not a reserved word.</p><p>Database name. Maximum length: 31. It must match ^[a-z][a-z0-9_]{0,30}$ and cannot be a reserved word.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Database region: ap-guangzhou or ap-singapore. It cannot be replaced by the common parameter Region.</p><p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore.</p>
    */
    @SerializedName("DatabaseRegion")
    @Expose
    private String DatabaseRegion;

    /**
    * <p>ID of the project to bind. If omitted, no project is bound.</p><p>Project ID. If not specified, no project is bound. If specified, the project is bound after the database becomes READY, and the alias defaults to Name.</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>Binding alias. It takes effect only when ProjectId is specified. It defaults to Name and must be unique within the same project.</p><p>It takes effect only when ProjectId is also passed in. Default value: Name. It must match ^[A-Za-z][A-Za-z0-9_]{0,62}$ and be unique within the same project.</p>
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

    /**
    * <p>Display name. Maximum length: 128. It defaults to Name.</p><p>Display name. Maximum length: 128. It defaults to Name.</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
     * Get <p>Workspace ID, which must belong to the current account.</p><p>Makers site ID. The site guard uses it to confirm that the site belongs to the current account.</p> 
     * @return ZoneId <p>Workspace ID, which must belong to the current account.</p><p>Makers site ID. The site guard uses it to confirm that the site belongs to the current account.</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Workspace ID, which must belong to the current account.</p><p>Makers site ID. The site guard uses it to confirm that the site belongs to the current account.</p>
     * @param ZoneId <p>Workspace ID, which must belong to the current account.</p><p>Makers site ID. The site guard uses it to confirm that the site belongs to the current account.</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>Database name, 1–31 characters, starting with a lowercase letter, containing only lowercase letters, digits, or underscores, and not a reserved word.</p><p>Database name. Maximum length: 31. It must match ^[a-z][a-z0-9_]{0,30}$ and cannot be a reserved word.</p> 
     * @return Name <p>Database name, 1–31 characters, starting with a lowercase letter, containing only lowercase letters, digits, or underscores, and not a reserved word.</p><p>Database name. Maximum length: 31. It must match ^[a-z][a-z0-9_]{0,30}$ and cannot be a reserved word.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Database name, 1–31 characters, starting with a lowercase letter, containing only lowercase letters, digits, or underscores, and not a reserved word.</p><p>Database name. Maximum length: 31. It must match ^[a-z][a-z0-9_]{0,30}$ and cannot be a reserved word.</p>
     * @param Name <p>Database name, 1–31 characters, starting with a lowercase letter, containing only lowercase letters, digits, or underscores, and not a reserved word.</p><p>Database name. Maximum length: 31. It must match ^[a-z][a-z0-9_]{0,30}$ and cannot be a reserved word.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Database region: ap-guangzhou or ap-singapore. It cannot be replaced by the common parameter Region.</p><p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore.</p> 
     * @return DatabaseRegion <p>Database region: ap-guangzhou or ap-singapore. It cannot be replaced by the common parameter Region.</p><p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore.</p>
     */
    public String getDatabaseRegion() {
        return this.DatabaseRegion;
    }

    /**
     * Set <p>Database region: ap-guangzhou or ap-singapore. It cannot be replaced by the common parameter Region.</p><p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore.</p>
     * @param DatabaseRegion <p>Database region: ap-guangzhou or ap-singapore. It cannot be replaced by the common parameter Region.</p><p>Region where the database resides. Valid values: ap-guangzhou and ap-singapore.</p>
     */
    public void setDatabaseRegion(String DatabaseRegion) {
        this.DatabaseRegion = DatabaseRegion;
    }

    /**
     * Get <p>ID of the project to bind. If omitted, no project is bound.</p><p>Project ID. If not specified, no project is bound. If specified, the project is bound after the database becomes READY, and the alias defaults to Name.</p> 
     * @return ProjectId <p>ID of the project to bind. If omitted, no project is bound.</p><p>Project ID. If not specified, no project is bound. If specified, the project is bound after the database becomes READY, and the alias defaults to Name.</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>ID of the project to bind. If omitted, no project is bound.</p><p>Project ID. If not specified, no project is bound. If specified, the project is bound after the database becomes READY, and the alias defaults to Name.</p>
     * @param ProjectId <p>ID of the project to bind. If omitted, no project is bound.</p><p>Project ID. If not specified, no project is bound. If specified, the project is bound after the database becomes READY, and the alias defaults to Name.</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>Binding alias. It takes effect only when ProjectId is specified. It defaults to Name and must be unique within the same project.</p><p>It takes effect only when ProjectId is also passed in. Default value: Name. It must match ^[A-Za-z][A-Za-z0-9_]{0,62}$ and be unique within the same project.</p> 
     * @return Alias <p>Binding alias. It takes effect only when ProjectId is specified. It defaults to Name and must be unique within the same project.</p><p>It takes effect only when ProjectId is also passed in. Default value: Name. It must match ^[A-Za-z][A-Za-z0-9_]{0,62}$ and be unique within the same project.</p>
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>Binding alias. It takes effect only when ProjectId is specified. It defaults to Name and must be unique within the same project.</p><p>It takes effect only when ProjectId is also passed in. Default value: Name. It must match ^[A-Za-z][A-Za-z0-9_]{0,62}$ and be unique within the same project.</p>
     * @param Alias <p>Binding alias. It takes effect only when ProjectId is specified. It defaults to Name and must be unique within the same project.</p><p>It takes effect only when ProjectId is also passed in. Default value: Name. It must match ^[A-Za-z][A-Za-z0-9_]{0,62}$ and be unique within the same project.</p>
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
    }

    /**
     * Get <p>Display name. Maximum length: 128. It defaults to Name.</p><p>Display name. Maximum length: 128. It defaults to Name.</p> 
     * @return DisplayName <p>Display name. Maximum length: 128. It defaults to Name.</p><p>Display name. Maximum length: 128. It defaults to Name.</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>Display name. Maximum length: 128. It defaults to Name.</p><p>Display name. Maximum length: 128. It defaults to Name.</p>
     * @param DisplayName <p>Display name. Maximum length: 128. It defaults to Name.</p><p>Display name. Maximum length: 128. It defaults to Name.</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    public CreateDatabaseRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateDatabaseRequest(CreateDatabaseRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DatabaseRegion != null) {
            this.DatabaseRegion = new String(source.DatabaseRegion);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DatabaseRegion", this.DatabaseRegion);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);

    }
}

