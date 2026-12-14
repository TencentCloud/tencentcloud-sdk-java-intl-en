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
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AigcVideoRedrawOutputConfig extends AbstractModel {

    /**
    * <p>Storage mode. Valid values: <li>Permanent: Permanent storage. The generated video file will be stored in VOD, and FileId can be obtained in the event notification;</li> <li>Temporary: Temporary storage. The generated video file will not be stored in VOD, and a temporary access URL can be obtained in the event notification;</li>Default value: Temporary</p>
    */
    @SerializedName("StorageMode")
    @Expose
    private String StorageMode;

    /**
    * <p>Output media file name, up to 64 characters. If not specified, the system generates a file name.</p>
    */
    @SerializedName("MediaName")
    @Expose
    private String MediaName;

    /**
    * <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.<li>Default value: 0, indicating other categories.</li></p>
    */
    @SerializedName("ClassId")
    @Expose
    private Long ClassId;

    /**
    * <p>Expiration time of the output file. The file will be deleted after this time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p><p>Parameter format: 2025-12-28T00:35:00Z</p>
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
     * Get <p>Storage mode. Valid values: <li>Permanent: Permanent storage. The generated video file will be stored in VOD, and FileId can be obtained in the event notification;</li> <li>Temporary: Temporary storage. The generated video file will not be stored in VOD, and a temporary access URL can be obtained in the event notification;</li>Default value: Temporary</p> 
     * @return StorageMode <p>Storage mode. Valid values: <li>Permanent: Permanent storage. The generated video file will be stored in VOD, and FileId can be obtained in the event notification;</li> <li>Temporary: Temporary storage. The generated video file will not be stored in VOD, and a temporary access URL can be obtained in the event notification;</li>Default value: Temporary</p>
     */
    public String getStorageMode() {
        return this.StorageMode;
    }

    /**
     * Set <p>Storage mode. Valid values: <li>Permanent: Permanent storage. The generated video file will be stored in VOD, and FileId can be obtained in the event notification;</li> <li>Temporary: Temporary storage. The generated video file will not be stored in VOD, and a temporary access URL can be obtained in the event notification;</li>Default value: Temporary</p>
     * @param StorageMode <p>Storage mode. Valid values: <li>Permanent: Permanent storage. The generated video file will be stored in VOD, and FileId can be obtained in the event notification;</li> <li>Temporary: Temporary storage. The generated video file will not be stored in VOD, and a temporary access URL can be obtained in the event notification;</li>Default value: Temporary</p>
     */
    public void setStorageMode(String StorageMode) {
        this.StorageMode = StorageMode;
    }

    /**
     * Get <p>Output media file name, up to 64 characters. If not specified, the system generates a file name.</p> 
     * @return MediaName <p>Output media file name, up to 64 characters. If not specified, the system generates a file name.</p>
     */
    public String getMediaName() {
        return this.MediaName;
    }

    /**
     * Set <p>Output media file name, up to 64 characters. If not specified, the system generates a file name.</p>
     * @param MediaName <p>Output media file name, up to 64 characters. If not specified, the system generates a file name.</p>
     */
    public void setMediaName(String MediaName) {
        this.MediaName = MediaName;
    }

    /**
     * Get <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.<li>Default value: 0, indicating other categories.</li></p> 
     * @return ClassId <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.<li>Default value: 0, indicating other categories.</li></p>
     */
    public Long getClassId() {
        return this.ClassId;
    }

    /**
     * Set <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.<li>Default value: 0, indicating other categories.</li></p>
     * @param ClassId <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.<li>Default value: 0, indicating other categories.</li></p>
     */
    public void setClassId(Long ClassId) {
        this.ClassId = ClassId;
    }

    /**
     * Get <p>Expiration time of the output file. The file will be deleted after this time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p><p>Parameter format: 2025-12-28T00:35:00Z</p> 
     * @return ExpireTime <p>Expiration time of the output file. The file will be deleted after this time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p><p>Parameter format: 2025-12-28T00:35:00Z</p>
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set <p>Expiration time of the output file. The file will be deleted after this time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p><p>Parameter format: 2025-12-28T00:35:00Z</p>
     * @param ExpireTime <p>Expiration time of the output file. The file will be deleted after this time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p><p>Parameter format: 2025-12-28T00:35:00Z</p>
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    public AigcVideoRedrawOutputConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcVideoRedrawOutputConfig(AigcVideoRedrawOutputConfig source) {
        if (source.StorageMode != null) {
            this.StorageMode = new String(source.StorageMode);
        }
        if (source.MediaName != null) {
            this.MediaName = new String(source.MediaName);
        }
        if (source.ClassId != null) {
            this.ClassId = new Long(source.ClassId);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new String(source.ExpireTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StorageMode", this.StorageMode);
        this.setParamSimple(map, prefix + "MediaName", this.MediaName);
        this.setParamSimple(map, prefix + "ClassId", this.ClassId);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);

    }
}

