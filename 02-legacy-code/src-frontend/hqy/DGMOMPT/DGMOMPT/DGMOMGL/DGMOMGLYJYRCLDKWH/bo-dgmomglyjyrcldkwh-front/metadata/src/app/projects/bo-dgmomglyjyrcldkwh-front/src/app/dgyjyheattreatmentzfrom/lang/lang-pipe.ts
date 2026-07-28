
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheattreatmentzfrom/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","modalcontainer_9456":"","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/a2567ca0-c831-4bae-a5f0-fff68df7b1d7":"主键","QueryScheme/query-scheme-1/a2567ca0-c831-4bae-a5f0-fff68df7b1d7/placeHolder":"","QueryScheme/query-scheme-1/aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726":"版本","QueryScheme/query-scheme-1/aeb8d2ba-8a94-4bf1-9aea-2d2c9b2cb726/placeHolder":"","QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57":"热处理典卡号","QueryScheme/query-scheme-1/10e3eb94-db78-4aed-8d2d-2c7cfc995b57/placeHolder":"","QueryScheme/query-scheme-1/30f6236c-eedf-4684-afa5-2e0b36ae5872":"页数","QueryScheme/query-scheme-1/30f6236c-eedf-4684-afa5-2e0b36ae5872/placeHolder":"","QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2":"材质","QueryScheme/query-scheme-1/d04b14ec-17d5-4661-9005-6da2fd30fea2/placeHolder":"","QueryScheme/query-scheme-1/e1e18960-37e1-4e1a-9548-63092873002b":"保温温度","QueryScheme/query-scheme-1/e1e18960-37e1-4e1a-9548-63092873002b/placeHolder":"","QueryScheme/query-scheme-1/3d0bbc27-f733-459b-bd36-c7de68a9ab15":"上限温度","QueryScheme/query-scheme-1/3d0bbc27-f733-459b-bd36-c7de68a9ab15/placeHolder":"","QueryScheme/query-scheme-1/4d41dbb3-6dfe-48d9-843f-1dcf9da9162d":"下限温度","QueryScheme/query-scheme-1/4d41dbb3-6dfe-48d9-843f-1dcf9da9162d/placeHolder":"","QueryScheme/query-scheme-1/8f066ec1-b02e-4336-83c1-c161112a23b4":"允许增加时间","QueryScheme/query-scheme-1/8f066ec1-b02e-4336-83c1-c161112a23b4/placeHolder":"","QueryScheme/query-scheme-1/d2838fb7-5905-4db2-ab05-5e0065eaa552":"备用字段1","QueryScheme/query-scheme-1/d2838fb7-5905-4db2-ab05-5e0065eaa552/placeHolder":"","QueryScheme/query-scheme-1/0faf9783-04fd-4c6b-bf79-58b4b9526185":"备用字段2","QueryScheme/query-scheme-1/0faf9783-04fd-4c6b-bf79-58b4b9526185/placeHolder":"","QueryScheme/query-scheme-1/842e17c0-badb-4bd9-b7d1-c3664a152e9e":"备用字段3","QueryScheme/query-scheme-1/842e17c0-badb-4bd9-b7d1-c3664a152e9e/placeHolder":"","QueryScheme/query-scheme-1/c6ab09a9-68b6-4d54-9f27-35567e917edf":"备用字段4","QueryScheme/query-scheme-1/c6ab09a9-68b6-4d54-9f27-35567e917edf/placeHolder":"","QueryScheme/query-scheme-1/8adbb3b2-c8da-4319-933c-10d353bb8493":"备用字段5","QueryScheme/query-scheme-1/8adbb3b2-c8da-4319-933c-10d353bb8493/placeHolder":"","QueryScheme/query-scheme-1/6b4a97fd-da30-496a-a955-4a31ae865960":"备用字段6","QueryScheme/query-scheme-1/6b4a97fd-da30-496a-a955-4a31ae865960/placeHolder":"","QueryScheme/query-scheme-1/e6eac122-e16b-490b-9e08-14f04cb9cc01":"备用字段7","QueryScheme/query-scheme-1/e6eac122-e16b-490b-9e08-14f04cb9cc01/placeHolder":"","QueryScheme/query-scheme-1/83c31f02-3287-4842-b236-de869ef80681":"备用字段8","QueryScheme/query-scheme-1/83c31f02-3287-4842-b236-de869ef80681/placeHolder":"","QueryScheme/query-scheme-1/d776b1d0-5d6d-436d-ac92-43edef4d9a26":"备用字段9","QueryScheme/query-scheme-1/d776b1d0-5d6d-436d-ac92-43edef4d9a26/placeHolder":"","QueryScheme/query-scheme-1/06f4559e-b421-45c9-9631-5a2eeb77f3ab":"备用字段10","QueryScheme/query-scheme-1/06f4559e-b421-45c9-9631-5a2eeb77f3ab/placeHolder":"","QueryScheme/query-scheme-1/24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/24bbcdb8-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/24bbcdb8-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/24bbcdb8-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/24bbcdb8-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/24bbcdb8-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/24bbcdb8-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/placeHolder":"","QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/control/enumValues/true":"true","QueryScheme/query-scheme-1/f203ece6-f12c-4383-82ad-97ca458418b7/control/enumValues/false":"false","QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4":"状态","QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/placeHolder":"","QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/true":"停用","QueryScheme/query-scheme-1/68098d8f-b69e-456b-b560-46bdb5a89de4/control/enumValues/false":"启用","QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3":"所属工厂","QueryScheme/query-scheme-1/28bc5c73-5ae7-4b8b-9078-6727bd2db7b3/placeHolder":"","QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82":"冷却方式","QueryScheme/query-scheme-1/c2abfc0a-34ab-4ff2-a835-4452730fba82/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"热处理典卡表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_0549":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momHeatNumber_10e3eb94_jh20":"热处理典卡号","momWorkshop_MomWorkshop_MomFactoryName_722b7c94_px8j":"工厂名称","momPage_30f6236c_xya7":"页数","momMaterial_d04b14ec_9dqh":"材质","momInStoveTemp_53f9997a_gjhn":"入炉温度","momInterrogSpeed_04b76c59_8h77":"升温速度","momHeatPreservation_e1e18960_oecc":"保温温度","momHoldingTime_5e3202f1_wj4b":"保温时间","momCoolingRate_6f579b70_6zrt":"降温速度","momCoolingType_c2abfc0a_jd9e":"冷却方式","momOutStoveTemp_d60ee12d_kv03":"出炉温度","momUpperLimit_3d0bbc27_8njn":"上限温度","momLowerLimit_4d41dbb3_vfoz":"下限温度","momAddTime_8f066ec1_hwj8":"允许增加时间","momState_68098d8f_ij7w":"状态","GridField/momState_68098d8f_ij7w/formatter/trueText":"停用","GridField/momState_68098d8f_ij7w/formatter/falseText":"启用","momNotes_b6b04d67_rzxw":"备注","momCreateEdit_LastChangedBy_24bbcdb8_5jf1":"最后修改人","momCreateEdit_LastChangedOn_24bbcdb8_ea53":"最后修改时间","mompdfFile_FileName_78ef666a_uas0":"附件名称","modalcontainer_0549_dgyjyheattreatmenttfrom_button-add":"新增","modalcontainer_0549_dgyjyheattreatmenttfrom_button-edit":"编辑","modalcontainer_0549_dgyjyheattreatmenttfrom_momNumberPage_97dc32bb_c7dt":"典卡号和页数","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momNumberPage_97dc32bb_c7dt/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHeatPreservation_0797d3ec_y2dg/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momLowerLimit_c2298afb_ie24/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momUpperLimit_85003dff_5w40/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momNotes_1a936b51_c6p9":"备注","modalcontainer_0549_dgyjyheattreatmenttfrom_MultiTextBox/momNotes_1a936b51_c6p9/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-yy3b":"预览2","modalcontainer_0549_dgyjyheattreatmenttfrom_root-component":"","modalcontainer_0549_dgyjyheattreatmenttfrom_root-layout":"","modalcontainer_0549_dgyjyheattreatmenttfrom_page-header":"","modalcontainer_0549_dgyjyheattreatmenttfrom_header-nav":"","modalcontainer_0549_dgyjyheattreatmenttfrom_header-title-container":"","modalcontainer_0549_dgyjyheattreatmenttfrom_page-header-title":"","modalcontainer_0549_dgyjyheattreatmenttfrom_title":"热处理典卡维护","modalcontainer_0549_dgyjyheattreatmenttfrom_page-header-toolbar":"","modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-e8nf":"文件上传","modalcontainer_0549_dgyjyheattreatmenttfrom_toolBarItem-tipm":"文件预览","modalcontainer_0549_dgyjyheattreatmenttfrom_button-save":"保存","modalcontainer_0549_dgyjyheattreatmenttfrom_button-cancel":"取消","modalcontainer_0549_dgyjyheattreatmenttfrom_main-container":"","modalcontainer_0549_dgyjyheattreatmenttfrom_like-card-container":"","modalcontainer_0549_dgyjyheattreatmenttfrom_basic-form-component-ref":"","modalcontainer_0549_dgyjyheattreatmenttfrom_basic-form-component":"","modalcontainer_0549_dgyjyheattreatmenttfrom_basic-form-section":"","modalcontainer_0549_dgyjyheattreatmenttfrom_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_0549_dgyjyheattreatmenttfrom_Section/basic-form-section/subTitle":"","modalcontainer_0549_dgyjyheattreatmenttfrom_basic-form-layout":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatNumber_0ce9dbb5_sy0i":"热处理典卡号","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHeatNumber_0ce9dbb5_sy0i/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momPage_11be0055_7p0u":"页数","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momPage_11be0055_7p0u/placeHolder":"XXX/XXX","modalcontainer_0549_dgyjyheattreatmenttfrom_momMaterial_b1fe3831_n4yj":"材质","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momMaterial_b1fe3831_n4yj/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momHeatPreservation_0797d3ec_y2dg":"保温温度","modalcontainer_0549_dgyjyheattreatmenttfrom_NumberSpinner/momHeatPreservation_0797d3ec_y2dg/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momLowerLimit_c2298afb_ie24":"下限温度","modalcontainer_0549_dgyjyheattreatmenttfrom_NumberSpinner/momLowerLimit_c2298afb_ie24/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momUpperLimit_85003dff_5w40":"上限温度","modalcontainer_0549_dgyjyheattreatmenttfrom_NumberSpinner/momUpperLimit_85003dff_5w40/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momAddTime_e9216e7c_2szl":"允许增加时间","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momAddTime_e9216e7c_2szl/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn":"工厂名称","modalcontainer_0549_dgyjyheattreatmenttfrom_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/dialogTitle":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momInStoveTemp_38e2c512_p5j3":"入炉温度","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momInStoveTemp_38e2c512_p5j3/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momInterrogSpeed_9cd741b8_g85v":"升温速度","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momInterrogSpeed_9cd741b8_g85v/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momHoldingTime_22c11620_9ztb":"保温时间","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momHoldingTime_22c11620_9ztb/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingRate_e99389d8_afja":"降温速度","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momCoolingRate_e99389d8_afja/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momCoolingType_6ccbad9a_22sk":"冷却方式","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momCoolingType_6ccbad9a_22sk/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momOutStoveTemp_4bf3905f_76in":"出炉温度","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/momOutStoveTemp_4bf3905f_76in/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_momNotes_1a936b51_379v":"备注","modalcontainer_0549_dgyjyheattreatmenttfrom_MultiTextBox/momNotes_1a936b51_379v/placeHolder":"","modalcontainer_0549_dgyjyheattreatmenttfrom_mompdfFile_FileName_9ea9650f_3qrl":"附件名称","modalcontainer_0549_dgyjyheattreatmenttfrom_TextBox/mompdfFile_FileName_9ea9650f_3qrl/placeHolder":""}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgyjyheattreatmentzfrom/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}
