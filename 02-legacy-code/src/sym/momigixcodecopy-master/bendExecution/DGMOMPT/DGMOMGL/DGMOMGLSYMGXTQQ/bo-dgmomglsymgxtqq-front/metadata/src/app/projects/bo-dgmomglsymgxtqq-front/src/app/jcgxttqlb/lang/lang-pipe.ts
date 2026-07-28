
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/jcgxttqlb/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/8d8ec304-35d8-4f06-bcc3-3897b045a3df":"主键","QueryScheme/query-scheme-1/8d8ec304-35d8-4f06-bcc3-3897b045a3df/placeHolder":"","QueryScheme/query-scheme-1/8e0e25d4-524a-471a-9103-812d018613a7":"版本","QueryScheme/query-scheme-1/8e0e25d4-524a-471a-9103-812d018613a7/placeHolder":"","QueryScheme/query-scheme-1/7476289c-2041-4ff6-ad13-befe1490d07f":"线别","QueryScheme/query-scheme-1/7476289c-2041-4ff6-ad13-befe1490d07f/placeHolder":"","QueryScheme/query-scheme-1/7476289c-2041-4ff6-ad13-befe1490d07f/control/enumValues/0":"自动线","QueryScheme/query-scheme-1/7476289c-2041-4ff6-ad13-befe1490d07f/control/enumValues/1":"手工线","QueryScheme/query-scheme-1/5a4f9b25-3e38-4a41-85e6-51c7151f90c9":"加工类别","QueryScheme/query-scheme-1/5a4f9b25-3e38-4a41-85e6-51c7151f90c9/placeHolder":"","QueryScheme/query-scheme-1/5a4f9b25-3e38-4a41-85e6-51c7151f90c9/control/enumValues/0":"机焊","QueryScheme/query-scheme-1/5a4f9b25-3e38-4a41-85e6-51c7151f90c9/control/enumValues/1":"手氩","QueryScheme/query-scheme-1/60364ae2-b1b5-466f-b3b6-66132cef26c5":"壁厚上限值","QueryScheme/query-scheme-1/60364ae2-b1b5-466f-b3b6-66132cef26c5/placeHolder":"","QueryScheme/query-scheme-1/ed0ca858-db7f-42d9-a49e-6c56945f6ab1":"壁厚范围","QueryScheme/query-scheme-1/ed0ca858-db7f-42d9-a49e-6c56945f6ab1/placeHolder":"","QueryScheme/query-scheme-1/4c397b33-4606-477a-9cce-55745e16fcdd":"壁厚上限值比较符","QueryScheme/query-scheme-1/4c397b33-4606-477a-9cce-55745e16fcdd/placeHolder":"","QueryScheme/query-scheme-1/4c397b33-4606-477a-9cce-55745e16fcdd/control/enumValues/0":"<","QueryScheme/query-scheme-1/4c397b33-4606-477a-9cce-55745e16fcdd/control/enumValues/1":"≤","QueryScheme/query-scheme-1/44867ff4-c71c-4cee-85ba-19ffb2d9db2e":"壁厚下限值比较符","QueryScheme/query-scheme-1/44867ff4-c71c-4cee-85ba-19ffb2d9db2e/placeHolder":"","QueryScheme/query-scheme-1/44867ff4-c71c-4cee-85ba-19ffb2d9db2e/control/enumValues/0":">","QueryScheme/query-scheme-1/44867ff4-c71c-4cee-85ba-19ffb2d9db2e/control/enumValues/1":"≥","QueryScheme/query-scheme-1/4798344e-fb0c-401a-ae5c-617bb361ac0a":"提前期(h)","QueryScheme/query-scheme-1/4798344e-fb0c-401a-ae5c-617bb361ac0a/placeHolder":"","QueryScheme/query-scheme-1/df6b91db-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/df6b91db-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/df6b91db-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/df6b91db-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/df6b91db-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/df6b91db-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/df6b91db-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/df6b91db-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/edd130f4-3003-4752-830d-c9f420557794":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/edd130f4-3003-4752-830d-c9f420557794/placeHolder":"","QueryScheme/query-scheme-1/edd130f4-3003-4752-830d-c9f420557794/control/enumValues/true":"true","QueryScheme/query-scheme-1/edd130f4-3003-4752-830d-c9f420557794/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"接长工序提前期列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","modalcontainer_7395":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_7476289c_3531":"线别","GridField/momLineType_7476289c_3531/enumData/0":"自动线","GridField/momLineType_7476289c_3531/enumData/1":"手工线","momProcesCate_5a4f9b25_oqns":"加工类别","GridField/momProcesCate_5a4f9b25_oqns/enumData/0":"机焊","GridField/momProcesCate_5a4f9b25_oqns/enumData/1":"手氩","momWallThickrange_fcf30c4f_1pbz":"壁厚范围","momLeadTime_4798344e_8ity":"提前期(天)","momCreateEdit_CreatedBy_df6b91db_tkuh":"创建人","momCreateEdit_CreatedOn_df6b91db_wccu":"创建时间","momCreateEdit_LastChangedBy_df6b91db_6mbu":"最后修改人","momCreateEdit_LastChangedOn_df6b91db_u66v":"最后修改时间"}};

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
          const versionKey = "jcgxttqlb/" + langCode + ".json";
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
