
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/dgmomglyjyzzjyfromt/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momLevelType_ada98b78_4cht/placeHolder":"","EnumField/momLevelSort_5934ebca_phqz/enumData/3":"硬度壁厚","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"制造检验标准弹框","page-header-toolbar":"","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momLevelSort_5934ebca_phqz":"标准分类","EnumField/momLevelSort_5934ebca_phqz/placeHolder":"","EnumField/momLevelSort_5934ebca_phqz/enumData/0":"制造标准","EnumField/momLevelSort_5934ebca_phqz/enumData/1":"检验标准","EnumField/momLevelSort_5934ebca_phqz/enumData/2":"制造/检验标准","momLLevelCode_bd969e5c_c516":"标准编码","TextBox/momLLevelCode_bd969e5c_c516/placeHolder":"","momLevelName_2eed3336_vmyu":"标准名称","TextBox/momLevelName_2eed3336_vmyu/placeHolder":"","momLevelType_ada98b78_4cht":"标准类型","EnumField/momLevelType_ada98b78_4cht/placeHolder":"","EnumField/momLevelType_ada98b78_4cht/enumData/0":"法规","EnumField/momLevelType_ada98b78_4cht/enumData/1":"行业标准","EnumField/momLevelType_ada98b78_4cht/enumData/2":"公司标准","EnumField/momLevelType_ada98b78_4cht/enumData/3":"国标","EnumField/momLevelType_ada98b78_4cht/enumData/4":"欧标","EnumField/momLevelType_ada98b78_4cht/enumData/5":"阿斯米","EnumField/momLevelType_ada98b78_4cht/enumData/6":"民用核电 ","EnumField/momLevelType_ada98b78_4cht/enumData/7":"硬度壁厚","momNotes_39715e01_rvhk":"备注","MultiTextBox/momNotes_39715e01_rvhk/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglyjyzzjyfromt/" + langCode + ".json";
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
