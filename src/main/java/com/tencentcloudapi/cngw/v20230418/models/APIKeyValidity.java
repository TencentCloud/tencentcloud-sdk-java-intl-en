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

public class APIKeyValidity extends AbstractModel {

    /**
    * <p>Validity period mode: Permanent, Date, or Duration. This parameter is required and case-sensitive.</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>Required when Mode=Date, in the format YYYY-MM-DD. The expiration time is calculated as the last valid integer second of the day in the specified TimeZone. This parameter is not allowed for other modes. The final expiration time cannot exceed five calendar years.</p>
    */
    @SerializedName("Date")
    @Expose
    private String Date;

    /**
    * <p>Required when Mode=Duration. It must be a positive integer. The maximum value is 1827 when Unit=Day, 60 when Unit=Month, and 5 when Unit=Year. The final expiration time cannot exceed five calendar years. This parameter is not allowed for other modes.</p>
    */
    @SerializedName("Amount")
    @Expose
    private Long Amount;

    /**
    * <p>Required when Mode=Duration. Valid values: Day, Month, and Year. This parameter is not allowed for other modes.</p>
    */
    @SerializedName("Unit")
    @Expose
    private String Unit;

    /**
    * <p>Required when Mode=Date or Duration. It must be an IANA time zone, for example, Asia/Shanghai. Empty values or Local are not accepted. This parameter is not allowed in Permanent mode.</p>
    */
    @SerializedName("TimeZone")
    @Expose
    private String TimeZone;

    /**
    * <p>Days before expiration to send reminders. Defaults to [30,7,1] when omitted for limited validity periods. It supports up to 10 unique integers in the range of 1–1827, stored in descending order. To disable reminders, explicitly set DisableReminder=true. The backend supports an empty array to disable reminders, but TencentCloud API forwarding may omit empty arrays, so [] alone cannot be relied on to express the intent to disable reminders. In Permanent mode, only an empty reminder configuration is allowed.</p>
    */
    @SerializedName("ReminderDays")
    @Expose
    private Long [] ReminderDays;

    /**
    * <p>Whether to disable expiration reminders. When set to true, the reminder days are cleared. ReminderDays must be omitted or passed as an empty array, and cannot be set together with a non-empty ReminderDays. When set to false or omitted, the ReminderDays rules apply. For limited validity periods, if ReminderDays is not passed, it defaults to [30,7,1]. This field does not modify the key's validity period, enablement status, or plaintext display count.</p>
    */
    @SerializedName("DisableReminder")
    @Expose
    private Boolean DisableReminder;

    /**
     * Get <p>Validity period mode: Permanent, Date, or Duration. This parameter is required and case-sensitive.</p> 
     * @return Mode <p>Validity period mode: Permanent, Date, or Duration. This parameter is required and case-sensitive.</p>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>Validity period mode: Permanent, Date, or Duration. This parameter is required and case-sensitive.</p>
     * @param Mode <p>Validity period mode: Permanent, Date, or Duration. This parameter is required and case-sensitive.</p>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>Required when Mode=Date, in the format YYYY-MM-DD. The expiration time is calculated as the last valid integer second of the day in the specified TimeZone. This parameter is not allowed for other modes. The final expiration time cannot exceed five calendar years.</p> 
     * @return Date <p>Required when Mode=Date, in the format YYYY-MM-DD. The expiration time is calculated as the last valid integer second of the day in the specified TimeZone. This parameter is not allowed for other modes. The final expiration time cannot exceed five calendar years.</p>
     */
    public String getDate() {
        return this.Date;
    }

    /**
     * Set <p>Required when Mode=Date, in the format YYYY-MM-DD. The expiration time is calculated as the last valid integer second of the day in the specified TimeZone. This parameter is not allowed for other modes. The final expiration time cannot exceed five calendar years.</p>
     * @param Date <p>Required when Mode=Date, in the format YYYY-MM-DD. The expiration time is calculated as the last valid integer second of the day in the specified TimeZone. This parameter is not allowed for other modes. The final expiration time cannot exceed five calendar years.</p>
     */
    public void setDate(String Date) {
        this.Date = Date;
    }

    /**
     * Get <p>Required when Mode=Duration. It must be a positive integer. The maximum value is 1827 when Unit=Day, 60 when Unit=Month, and 5 when Unit=Year. The final expiration time cannot exceed five calendar years. This parameter is not allowed for other modes.</p> 
     * @return Amount <p>Required when Mode=Duration. It must be a positive integer. The maximum value is 1827 when Unit=Day, 60 when Unit=Month, and 5 when Unit=Year. The final expiration time cannot exceed five calendar years. This parameter is not allowed for other modes.</p>
     */
    public Long getAmount() {
        return this.Amount;
    }

    /**
     * Set <p>Required when Mode=Duration. It must be a positive integer. The maximum value is 1827 when Unit=Day, 60 when Unit=Month, and 5 when Unit=Year. The final expiration time cannot exceed five calendar years. This parameter is not allowed for other modes.</p>
     * @param Amount <p>Required when Mode=Duration. It must be a positive integer. The maximum value is 1827 when Unit=Day, 60 when Unit=Month, and 5 when Unit=Year. The final expiration time cannot exceed five calendar years. This parameter is not allowed for other modes.</p>
     */
    public void setAmount(Long Amount) {
        this.Amount = Amount;
    }

    /**
     * Get <p>Required when Mode=Duration. Valid values: Day, Month, and Year. This parameter is not allowed for other modes.</p> 
     * @return Unit <p>Required when Mode=Duration. Valid values: Day, Month, and Year. This parameter is not allowed for other modes.</p>
     */
    public String getUnit() {
        return this.Unit;
    }

    /**
     * Set <p>Required when Mode=Duration. Valid values: Day, Month, and Year. This parameter is not allowed for other modes.</p>
     * @param Unit <p>Required when Mode=Duration. Valid values: Day, Month, and Year. This parameter is not allowed for other modes.</p>
     */
    public void setUnit(String Unit) {
        this.Unit = Unit;
    }

    /**
     * Get <p>Required when Mode=Date or Duration. It must be an IANA time zone, for example, Asia/Shanghai. Empty values or Local are not accepted. This parameter is not allowed in Permanent mode.</p> 
     * @return TimeZone <p>Required when Mode=Date or Duration. It must be an IANA time zone, for example, Asia/Shanghai. Empty values or Local are not accepted. This parameter is not allowed in Permanent mode.</p>
     */
    public String getTimeZone() {
        return this.TimeZone;
    }

    /**
     * Set <p>Required when Mode=Date or Duration. It must be an IANA time zone, for example, Asia/Shanghai. Empty values or Local are not accepted. This parameter is not allowed in Permanent mode.</p>
     * @param TimeZone <p>Required when Mode=Date or Duration. It must be an IANA time zone, for example, Asia/Shanghai. Empty values or Local are not accepted. This parameter is not allowed in Permanent mode.</p>
     */
    public void setTimeZone(String TimeZone) {
        this.TimeZone = TimeZone;
    }

    /**
     * Get <p>Days before expiration to send reminders. Defaults to [30,7,1] when omitted for limited validity periods. It supports up to 10 unique integers in the range of 1–1827, stored in descending order. To disable reminders, explicitly set DisableReminder=true. The backend supports an empty array to disable reminders, but TencentCloud API forwarding may omit empty arrays, so [] alone cannot be relied on to express the intent to disable reminders. In Permanent mode, only an empty reminder configuration is allowed.</p> 
     * @return ReminderDays <p>Days before expiration to send reminders. Defaults to [30,7,1] when omitted for limited validity periods. It supports up to 10 unique integers in the range of 1–1827, stored in descending order. To disable reminders, explicitly set DisableReminder=true. The backend supports an empty array to disable reminders, but TencentCloud API forwarding may omit empty arrays, so [] alone cannot be relied on to express the intent to disable reminders. In Permanent mode, only an empty reminder configuration is allowed.</p>
     */
    public Long [] getReminderDays() {
        return this.ReminderDays;
    }

    /**
     * Set <p>Days before expiration to send reminders. Defaults to [30,7,1] when omitted for limited validity periods. It supports up to 10 unique integers in the range of 1–1827, stored in descending order. To disable reminders, explicitly set DisableReminder=true. The backend supports an empty array to disable reminders, but TencentCloud API forwarding may omit empty arrays, so [] alone cannot be relied on to express the intent to disable reminders. In Permanent mode, only an empty reminder configuration is allowed.</p>
     * @param ReminderDays <p>Days before expiration to send reminders. Defaults to [30,7,1] when omitted for limited validity periods. It supports up to 10 unique integers in the range of 1–1827, stored in descending order. To disable reminders, explicitly set DisableReminder=true. The backend supports an empty array to disable reminders, but TencentCloud API forwarding may omit empty arrays, so [] alone cannot be relied on to express the intent to disable reminders. In Permanent mode, only an empty reminder configuration is allowed.</p>
     */
    public void setReminderDays(Long [] ReminderDays) {
        this.ReminderDays = ReminderDays;
    }

    /**
     * Get <p>Whether to disable expiration reminders. When set to true, the reminder days are cleared. ReminderDays must be omitted or passed as an empty array, and cannot be set together with a non-empty ReminderDays. When set to false or omitted, the ReminderDays rules apply. For limited validity periods, if ReminderDays is not passed, it defaults to [30,7,1]. This field does not modify the key's validity period, enablement status, or plaintext display count.</p> 
     * @return DisableReminder <p>Whether to disable expiration reminders. When set to true, the reminder days are cleared. ReminderDays must be omitted or passed as an empty array, and cannot be set together with a non-empty ReminderDays. When set to false or omitted, the ReminderDays rules apply. For limited validity periods, if ReminderDays is not passed, it defaults to [30,7,1]. This field does not modify the key's validity period, enablement status, or plaintext display count.</p>
     */
    public Boolean getDisableReminder() {
        return this.DisableReminder;
    }

    /**
     * Set <p>Whether to disable expiration reminders. When set to true, the reminder days are cleared. ReminderDays must be omitted or passed as an empty array, and cannot be set together with a non-empty ReminderDays. When set to false or omitted, the ReminderDays rules apply. For limited validity periods, if ReminderDays is not passed, it defaults to [30,7,1]. This field does not modify the key's validity period, enablement status, or plaintext display count.</p>
     * @param DisableReminder <p>Whether to disable expiration reminders. When set to true, the reminder days are cleared. ReminderDays must be omitted or passed as an empty array, and cannot be set together with a non-empty ReminderDays. When set to false or omitted, the ReminderDays rules apply. For limited validity periods, if ReminderDays is not passed, it defaults to [30,7,1]. This field does not modify the key's validity period, enablement status, or plaintext display count.</p>
     */
    public void setDisableReminder(Boolean DisableReminder) {
        this.DisableReminder = DisableReminder;
    }

    public APIKeyValidity() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public APIKeyValidity(APIKeyValidity source) {
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.Date != null) {
            this.Date = new String(source.Date);
        }
        if (source.Amount != null) {
            this.Amount = new Long(source.Amount);
        }
        if (source.Unit != null) {
            this.Unit = new String(source.Unit);
        }
        if (source.TimeZone != null) {
            this.TimeZone = new String(source.TimeZone);
        }
        if (source.ReminderDays != null) {
            this.ReminderDays = new Long[source.ReminderDays.length];
            for (int i = 0; i < source.ReminderDays.length; i++) {
                this.ReminderDays[i] = new Long(source.ReminderDays[i]);
            }
        }
        if (source.DisableReminder != null) {
            this.DisableReminder = new Boolean(source.DisableReminder);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "Date", this.Date);
        this.setParamSimple(map, prefix + "Amount", this.Amount);
        this.setParamSimple(map, prefix + "Unit", this.Unit);
        this.setParamSimple(map, prefix + "TimeZone", this.TimeZone);
        this.setParamArraySimple(map, prefix + "ReminderDays.", this.ReminderDays);
        this.setParamSimple(map, prefix + "DisableReminder", this.DisableReminder);

    }
}

