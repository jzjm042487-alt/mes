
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgjtwh-front/performanceallocationwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq/placeHolder":"","TextBox/standardProcess_StandardProcess_MomProcessName_e989367b_wl5y/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"绩效配置维护页面","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","externalDiameter_d394ccf8_rzqa":"外径","TextBox/externalDiameter_d394ccf8_rzqa/placeHolder":"","wallThickness_758ee45a_f1za":"壁厚","TextBox/wallThickness_758ee45a_f1za/placeHolder":"","processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq":"工序关联","LookupEdit/processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq/placeHolder":"","LookupEdit/processCorrelation_ProcessCorrelation_MomProcessName_696d9433_3ryq/dialogTitle":"","standardProcess_StandardProcess_MomProcessName_e989367b_wl5y":"标准工序","LookupEdit/standardProcess_StandardProcess_MomProcessName_e989367b_wl5y/placeHolder":"","LookupEdit/standardProcess_StandardProcess_MomProcessName_e989367b_wl5y/dialogTitle":"","coefficient1_ef0d9229_vy49":"系数1","TextBox/coefficient1_ef0d9229_vy49/placeHolder":"","coefficient2_93fd5226_2z2t":"系数2","TextBox/coefficient2_93fd5226_2z2t/placeHolder":"","momLength_af65a7a9_b75m":"长度","TextBox/momLength_af65a7a9_b75m/placeHolder":"","momWidth_42722542_4jm9":"宽度","TextBox/momWidth_42722542_4jm9/placeHolder":"","momHeight_d98c2813_pcym":"高度","TextBox/momHeight_d98c2813_pcym/placeHolder":""}};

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
          const versionKey = "performanceallocationwh/" + langCode + ".json";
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
