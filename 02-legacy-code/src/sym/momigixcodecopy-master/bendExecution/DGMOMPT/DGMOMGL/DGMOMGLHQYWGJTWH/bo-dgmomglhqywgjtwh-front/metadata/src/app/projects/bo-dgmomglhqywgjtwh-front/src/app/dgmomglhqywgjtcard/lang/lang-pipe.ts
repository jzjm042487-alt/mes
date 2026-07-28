
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgjtwh-front/dgmomglhqywgjtcard/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momDrawFileUP_AttachmentId_f616d482_rgfv":"附件Id","TextBox/momDrawFileUP_AttachmentId_f616d482_rgfv/placeHolder":"","momDrawFileUP_FileName_f616d482_nvaj":"附件名称","TextBox/momDrawFileUP_FileName_f616d482_nvaj/placeHolder":"","momDrawFileUP_FileSize_f616d482_zlq7":"附件大小","NumberSpinner/momDrawFileUP_FileSize_f616d482_zlq7/placeHolder":"","momDrawFileUP_FileCreateTime_f616d482_e2m4":"附件上传时间","DateBox/momDrawFileUP_FileCreateTime_f616d482_e2m4/placeHolder":"","momLeftStrSecLength_802ce160_7cgl":"左侧直段长度","NumberSpinner/momLeftStrSecLength_802ce160_7cgl/placeHolder":"","momRightStrSecLength_7dbc2554_sn7e":"右侧直段长度","NumberSpinner/momRightStrSecLength_7dbc2554_sn7e/placeHolder":"","momBendingRadius_1b6f8d3a_hu7y":"弯曲半径","TextBox/momBendingRadius_1b6f8d3a_hu7y/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"弯管简图维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","mombendCode_d847f02b_lvfp":"简图编号","TextBox/mombendCode_d847f02b_lvfp/placeHolder":"","mombendName_fc3e0b33_asok":"简图名称","TextBox/mombendName_fc3e0b33_asok/placeHolder":"","momTemplateValue_2d4bfc71_kknd":"模板取值","RadioGroup/momTemplateValue_2d4bfc71_kknd/1":"是","RadioGroup/momTemplateValue_2d4bfc71_kknd/0":"否","header-image":""}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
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
  transform(key: string, langCode: string, defaultValue?: string) {
    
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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgjtwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqywgjtcard/" + langCode + ".json";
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
