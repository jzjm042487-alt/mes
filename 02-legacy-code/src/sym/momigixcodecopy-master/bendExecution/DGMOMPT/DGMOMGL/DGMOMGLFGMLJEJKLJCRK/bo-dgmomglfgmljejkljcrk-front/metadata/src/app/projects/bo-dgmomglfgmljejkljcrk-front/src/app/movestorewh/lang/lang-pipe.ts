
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/movestorewh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"移库弹窗","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"","Section/basic-form-section/subTitle":"","basic-form-layout":"","momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv":"移入货位","LookupEdit/momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv/placeHolder":"","LookupEdit/momGoodsAllocationIn_MomGoodsAllocationIn_MomGoodsAllocation_0df5cdc1_1uzv/dialogTitle":"","momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_e5db839c_90bt":"移入库区","TextBox/momReservoirAreaIn_MomReservoirAreaIn_MomReservoirAreaName_e5db839c_90bt/placeHolder":"","moveNumber_1a711bb5_626k":"移库数量","NumberSpinner/moveNumber_1a711bb5_626k/placeHolder":"","momBoxNoIn_1c11cff7_d14a":"箱号","TextBox/momBoxNoIn_1c11cff7_d14a/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "movestorewh/" + langCode + ".json";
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
