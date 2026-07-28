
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/zpgxtqqwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"装配工序提前期维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-whbh":"批量编辑","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_8dec43d1_el9u":"线别","GridField/momLineType_8dec43d1_el9u/enumData/0":"自动线","GridField/momLineType_8dec43d1_el9u/enumData/1":"手工线","momLowerLimitTurns_8466667c_ph22":"圈数下限值","GridField/momLowerLimitTurns_8466667c_ph22/editor/momLowerLimitTurns_8466667c_gf6a":"圈数下限值","GridField/momLowerLimitTurns_8466667c_ph22/editor/NumberSpinner/momLowerLimitTurns_8466667c_gf6a/placeHolder":"","momLowerLimitOperator_e157731e_40vx":"下限值比较符","GridField/momLowerLimitOperator_e157731e_40vx/enumData/0":">","GridField/momLowerLimitOperator_e157731e_40vx/enumData/1":"≥","momUpperLimitTurns_6673d437_97lf":"圈数上限值","GridField/momUpperLimitTurns_6673d437_97lf/editor/momUpperLimitTurns_6673d437_2f0x":"圈数上限值","GridField/momUpperLimitTurns_6673d437_97lf/editor/NumberSpinner/momUpperLimitTurns_6673d437_2f0x/placeHolder":"","momUpperLimitOperator_fc7b9953_91b0":"上限值比较符","GridField/momUpperLimitOperator_fc7b9953_91b0/enumData/0":"<","GridField/momUpperLimitOperator_fc7b9953_91b0/enumData/1":"≤","momLeadTime_1173d6eb_8qkh":"提前期(h)","GridField/momLeadTime_1173d6eb_8qkh/editor/momLeadTime_1173d6eb_25xj":"提前期(h)","GridField/momLeadTime_1173d6eb_8qkh/editor/NumberSpinner/momLeadTime_1173d6eb_25xj/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "zpgxtqqwh/" + langCode + ".json";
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
