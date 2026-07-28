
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/wgtqqlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"弯管提前期列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-yvt5":"批量编辑","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_49505a39_lhnr":"线别","GridField/momLineType_49505a39_lhnr/enumData/0":"自动线","GridField/momLineType_49505a39_lhnr/enumData/1":"手工线","rNumber_8437df8b_yejk":"R数量","GridField/rNumber_8437df8b_yejk/enumData/0":"单R","GridField/rNumber_8437df8b_yejk/enumData/1":"双R","GridField/rNumber_8437df8b_yejk/enumData/2":"手弯","GridField/rNumber_8437df8b_yejk/enumData/3":"挤压","momLeadTime_b8a2735e_lgdt":"提前期(天)","GridField/momLeadTime_b8a2735e_lgdt/editor/momLeadTime_b8a2735e_2j21":"提前期(天)","GridField/momLeadTime_b8a2735e_lgdt/editor/NumberSpinner/momLeadTime_b8a2735e_2j21/placeHolder":"","momCreateEdit_CreatedBy_41fac3f2_eg0g":"创建人","GridField/momCreateEdit_CreatedBy_41fac3f2_eg0g/editor/momCreateEdit_CreatedBy_41fac3f2_o98g":"创建人","GridField/momCreateEdit_CreatedBy_41fac3f2_eg0g/editor/TextBox/momCreateEdit_CreatedBy_41fac3f2_o98g/placeHolder":"","momCreateEdit_CreatedOn_41fac3f2_zy6c":"创建时间","GridField/momCreateEdit_CreatedOn_41fac3f2_zy6c/editor/momCreateEdit_CreatedOn_41fac3f2_ol20":"创建时间","GridField/momCreateEdit_CreatedOn_41fac3f2_zy6c/editor/DateBox/momCreateEdit_CreatedOn_41fac3f2_ol20/placeHolder":"","momCreateEdit_LastChangedBy_41fac3f2_kyd6":"最后修改人","GridField/momCreateEdit_LastChangedBy_41fac3f2_kyd6/editor/momCreateEdit_LastChangedBy_41fac3f2_sa99":"最后修改人","GridField/momCreateEdit_LastChangedBy_41fac3f2_kyd6/editor/TextBox/momCreateEdit_LastChangedBy_41fac3f2_sa99/placeHolder":"","momCreateEdit_LastChangedOn_41fac3f2_qzlt":"最后修改时间","GridField/momCreateEdit_LastChangedOn_41fac3f2_qzlt/editor/momCreateEdit_LastChangedOn_41fac3f2_gop5":"最后修改时间","GridField/momCreateEdit_LastChangedOn_41fac3f2_qzlt/editor/DateBox/momCreateEdit_LastChangedOn_41fac3f2_gop5/placeHolder":""}};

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
          const versionKey = "wgtqqlist/" + langCode + ".json";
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
