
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/dgmomglsymbzglglyhform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"toolBarItem-intg":"测试","toolBarItem-uuiy":"按钮","toolBarItem-yk07":"下一页","header_7845":"","Header/header_7845/mainTitle":"标题","Header/header_7845/subTitle":"","gspuserwithorgname-4lp6-component-ref":"","gspuserwithorgname-4lp6-component":"","gspuserwithorgname-4lp6-form-section":"","Section/gspuserwithorgname-4lp6-form-section/mainTitle":"页面","Section/gspuserwithorgname-4lp6-form-section/subTitle":"","gspuserwithorgname-4lp6-form-layout":"","name_8802e453_veby":"页码","TextBox/name_8802e453_veby/placeHolder":"","htmltemplate_6041":"","TextBox/sysorgid_5afca21a_43xw/placeHolder":"","NumericBox/sysorgid_5afca21a_43xw/placeHolder":"","sysorgid_sysorgid_code_c6b7dd70_lzrr":"当前页","TextBox/sysorgid_sysorgid_code_c6b7dd70_lzrr/placeHolder":"","sysorgid_sysorgid_name_578458e1_g9ye":"跳转页","TextBox/sysorgid_sysorgid_name_578458e1_g9ye/placeHolder":"","sysorgid_5afca21a_43xw":"切换页","NumberSpinner/sysorgid_5afca21a_43xw/placeHolder":"","topageindex_a004a865_h9mh":"跳转指定页","TextBox/topageindex_a004a865_h9mh/placeHolder":"","turnpageindex_4d3b990c_0r9c":"翻页","NumberSpinner/turnpageindex_4d3b990c_0r9c/placeHolder":"","gspuserwithorgname-memq-component-ref":"","gspuserwithorgname-memq-component":"","gspuserwithorgname-memq-form-section":"","Section/gspuserwithorgname-memq-form-section/mainTitle":"系统用户","Section/gspuserwithorgname-memq-form-section/subTitle":"","gspuserwithorgname-memq-form-layout":"","pagenowindex_f89d32d7_r08n":"当前页","TextBox/pagenowindex_f89d32d7_r08n/placeHolder":"","pagenowindex_f89d32d7_adiq":"当前页","TextBox/pagenowindex_f89d32d7_adiq/placeHolder":"","gspuserwithorgname-74np-component-ref":"","gspuserwithorgname-74np-component":"","gspuserwithorgname-74np-form-section":"","Section/gspuserwithorgname-74np-form-section/mainTitle":"系统用户","Section/gspuserwithorgname-74np-form-section/subTitle":"","gspuserwithorgname-74np-form-layout":"","pagenowindex_f89d32d7_vuez":"当前页","TextBox/pagenowindex_f89d32d7_vuez/placeHolder":"","htmltemplate_3192":"","toolBarItem-z96e":"按钮","toolBarItem-1qxp":"按钮","toolBarItem-mzca":"上一页","toolBarItem-33i5":"下一页","toolBarItem-iyyc":"按钮","root-component":"","root-layout":"","main-container":"","multi-select-component-ref":"","multi-select-component":"","multi-select-layout":"","multiSelect":"","multi-select-toolbar-out":"","multi-select-toolbar":"","page-header-toolbar":"","button-save":"保存","button-cancel":"取消"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglsymbzglglyhform/" + langCode + ".json";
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
