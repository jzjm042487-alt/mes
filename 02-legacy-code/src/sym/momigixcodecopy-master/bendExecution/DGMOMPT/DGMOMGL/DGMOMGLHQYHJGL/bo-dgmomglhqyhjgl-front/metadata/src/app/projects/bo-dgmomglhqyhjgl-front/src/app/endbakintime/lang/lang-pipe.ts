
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/endbakintime/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momActualMinTemp_c2b69281_27kv":"实际最低温度","NumberSpinner/momActualMinTemp_c2b69281_27kv/placeHolder":"","momActualMaxTemp_95b3893b_r80a":"实际最高温度","NumberSpinner/momActualMaxTemp_95b3893b_r80a/placeHolder":"","momReachTempTime_05b1c3ad_e60p":"达到温度时间","DateBox/momReachTempTime_05b1c3ad_e60p/placeHolder":"","momEndBakingTime_cb140791_jhnh":"完成烘焙时间","DateBox/momEndBakingTime_cb140791_jhnh/placeHolder":"","momBy10_939b978c_kv8t":"备用字段10","TextBox/momBy10_939b978c_kv8t/placeHolder":"","Button-cloned-pyr1":"测试","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"结束烘焙时间","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","Button-cloned-o0tv":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momEndBakingTime_7bc64821_izpf":"完成烘焙时间","DateBox/momEndBakingTime_7bc64821_izpf/placeHolder":"","momActualMinTemp_a0d0a560_33so":"实际最低温度","NumberSpinner/momActualMinTemp_a0d0a560_33so/placeHolder":"","momActualMaxTemp_4e68cc33_htqq":"实际最高温度","NumberSpinner/momActualMaxTemp_4e68cc33_htqq/placeHolder":"","momReachTempTime_e134f12b_4cb6":"达到温度时间","DateBox/momReachTempTime_e134f12b_4cb6/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "endbakintime/" + langCode + ".json";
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
