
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyfurnacerulestfrom/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momHeatNumbePage_5906456c_ssie/placeHolder":"","momHeatNumbePage_5906456c_ssie":"热处理典卡号/页数","LookupEdit/momHeatNumbePage_5906456c_ssie/placeHolder":"","LookupEdit/momHeatNumbePage_5906456c_ssie/dialogTitle":"","momHLHeatNumbePage_8d665b0c_x6r3":"可合炉典卡号/页数","TextBox/momHLHeatNumbePage_8d665b0c_x6r3/placeHolder":"","momNode_25ccb2c9_wrnp":"备注","MultiTextBox/momNode_25ccb2c9_wrnp/placeHolder":"","button-add":"新增","button-edit":"编辑","momHLHeatNumbePage_MomHLHeatNumbePage_MomNumberPage_ac52d3aa_8c2u":"可合炉典卡号","LookupEdit/momHLHeatNumbePage_MomHLHeatNumbePage_MomNumberPage_ac52d3aa_8c2u/placeHolder":"","LookupEdit/momHLHeatNumbePage_MomHLHeatNumbePage_MomNumberPage_ac52d3aa_8c2u/dialogTitle":"","TextBox/momHLHeatNumbePage_8d665b0c_9w0v/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"合炉规则维护","page-header-toolbar":"","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momHeatNumbePage_MomHeatNumbePage_MomNumberPage_8ee95f30_ix00":"热处理典卡号","LookupEdit/momHeatNumbePage_MomHeatNumbePage_MomNumberPage_8ee95f30_ix00/placeHolder":"","LookupEdit/momHeatNumbePage_MomHeatNumbePage_MomNumberPage_8ee95f30_ix00/dialogTitle":"","momHLHeatNumbePage_8d665b0c_9w0v":"可合炉典卡号","LookupEdit/momHLHeatNumbePage_8d665b0c_9w0v/placeHolder":"","LookupEdit/momHLHeatNumbePage_8d665b0c_9w0v/dialogTitle":"","momNode_25ccb2c9_0osh":"备注","MultiTextBox/momNode_25ccb2c9_0osh/placeHolder":""}};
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
          const versionKey = "dgyjyfurnacerulestfrom/" + langCode + ".json";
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
