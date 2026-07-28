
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheattreatmenttfrom/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-add":"新增","button-edit":"编辑","momNumberPage_97dc32bb_c7dt":"典卡号和页数","TextBox/momNumberPage_97dc32bb_c7dt/placeHolder":"","TextBox/momHeatPreservation_0797d3ec_y2dg/placeHolder":"","TextBox/momLowerLimit_c2298afb_ie24/placeHolder":"","TextBox/momUpperLimit_85003dff_5w40/placeHolder":"","momNotes_1a936b51_c6p9":"备注","MultiTextBox/momNotes_1a936b51_c6p9/placeHolder":"","toolBarItem-yy3b":"预览2","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"热处理典卡维护","page-header-toolbar":"","toolBarItem-e8nf":"文件上传","toolBarItem-tipm":"文件预览","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momHeatNumber_0ce9dbb5_sy0i":"热处理典卡号","TextBox/momHeatNumber_0ce9dbb5_sy0i/placeHolder":"","momPage_11be0055_7p0u":"页数","TextBox/momPage_11be0055_7p0u/placeHolder":"XXX/XXX","momMaterial_b1fe3831_n4yj":"材质","TextBox/momMaterial_b1fe3831_n4yj/placeHolder":"","momHeatPreservation_0797d3ec_y2dg":"保温温度","NumberSpinner/momHeatPreservation_0797d3ec_y2dg/placeHolder":"","momLowerLimit_c2298afb_ie24":"下限温度","NumberSpinner/momLowerLimit_c2298afb_ie24/placeHolder":"","momUpperLimit_85003dff_5w40":"上限温度","NumberSpinner/momUpperLimit_85003dff_5w40/placeHolder":"","momAddTime_e9216e7c_2szl":"允许增加时间","TextBox/momAddTime_e9216e7c_2szl/placeHolder":"","momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn":"工厂名称","LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/placeHolder":"","LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_da899660_5wsn/dialogTitle":"","momInStoveTemp_38e2c512_p5j3":"入炉温度","TextBox/momInStoveTemp_38e2c512_p5j3/placeHolder":"","momInterrogSpeed_9cd741b8_g85v":"升温速度","TextBox/momInterrogSpeed_9cd741b8_g85v/placeHolder":"","momHoldingTime_22c11620_9ztb":"保温时间","TextBox/momHoldingTime_22c11620_9ztb/placeHolder":"","momCoolingRate_e99389d8_afja":"降温速度","TextBox/momCoolingRate_e99389d8_afja/placeHolder":"","momCoolingType_6ccbad9a_22sk":"冷却方式","TextBox/momCoolingType_6ccbad9a_22sk/placeHolder":"","momOutStoveTemp_4bf3905f_76in":"出炉温度","TextBox/momOutStoveTemp_4bf3905f_76in/placeHolder":"","momNotes_1a936b51_379v":"备注","MultiTextBox/momNotes_1a936b51_379v/placeHolder":"","mompdfFile_FileName_9ea9650f_3qrl":"附件名称","TextBox/mompdfFile_FileName_9ea9650f_3qrl/placeHolder":""}};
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
          const versionKey = "dgyjyheattreatmenttfrom/" + langCode + ".json";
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
