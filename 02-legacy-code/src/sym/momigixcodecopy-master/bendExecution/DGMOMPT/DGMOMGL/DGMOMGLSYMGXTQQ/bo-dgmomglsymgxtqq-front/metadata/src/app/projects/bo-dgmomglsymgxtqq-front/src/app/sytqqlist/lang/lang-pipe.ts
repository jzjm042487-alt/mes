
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/sytqqlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/e83b793c-1e29-4276-8fa3-b0fabdef878e":"主键","QueryScheme/query-scheme-1/e83b793c-1e29-4276-8fa3-b0fabdef878e/placeHolder":"","QueryScheme/query-scheme-1/d6f2b67e-113e-4bee-9284-d3022253ba35":"版本","QueryScheme/query-scheme-1/d6f2b67e-113e-4bee-9284-d3022253ba35/placeHolder":"","QueryScheme/query-scheme-1/7e84373d-5b24-401d-97fd-eed6183f68aa":"材质","QueryScheme/query-scheme-1/7e84373d-5b24-401d-97fd-eed6183f68aa/placeHolder":"","QueryScheme/query-scheme-1/86460e67-0780-4864-bb4c-4ef3f94a7052":"壁厚范围","QueryScheme/query-scheme-1/86460e67-0780-4864-bb4c-4ef3f94a7052/placeHolder":"","QueryScheme/query-scheme-1/663c0836-6a67-47bb-9693-a12c2dca2f30":"壁厚下限值","QueryScheme/query-scheme-1/663c0836-6a67-47bb-9693-a12c2dca2f30/placeHolder":"","QueryScheme/query-scheme-1/e51f8bc1-1a49-4f02-9915-04485c9ce267":"壁厚上限值比较符","QueryScheme/query-scheme-1/e51f8bc1-1a49-4f02-9915-04485c9ce267/placeHolder":"","QueryScheme/query-scheme-1/e51f8bc1-1a49-4f02-9915-04485c9ce267/control/enumValues/0":"<","QueryScheme/query-scheme-1/e51f8bc1-1a49-4f02-9915-04485c9ce267/control/enumValues/1":"≤","QueryScheme/query-scheme-1/16e9c333-9c5b-4d4a-b8d5-40cb905f9321":"壁厚下限值比较符","QueryScheme/query-scheme-1/16e9c333-9c5b-4d4a-b8d5-40cb905f9321/placeHolder":"","QueryScheme/query-scheme-1/16e9c333-9c5b-4d4a-b8d5-40cb905f9321/control/enumValues/0":">","QueryScheme/query-scheme-1/16e9c333-9c5b-4d4a-b8d5-40cb905f9321/control/enumValues/1":"≥","QueryScheme/query-scheme-1/b0e7da8e-c210-415d-af53-c651ce2c7210":"提前期(h)","QueryScheme/query-scheme-1/b0e7da8e-c210-415d-af53-c651ce2c7210/placeHolder":"","QueryScheme/query-scheme-1/2a800302-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/2a800302-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/2a800302-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/2a800302-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/2a800302-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/2a800302-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/2a800302-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/2a800302-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/74668c34-a3d6-4b08-b3a0-310112d415d5":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/74668c34-a3d6-4b08-b3a0-310112d415d5/placeHolder":"","QueryScheme/query-scheme-1/74668c34-a3d6-4b08-b3a0-310112d415d5/control/enumValues/true":"true","QueryScheme/query-scheme-1/74668c34-a3d6-4b08-b3a0-310112d415d5/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"水压工序提前期列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_5695":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_7e84373d_ib5w":"材质","momWallThickrange_88a3c2bc_daj0":"壁厚范围","momLeadTime_b0e7da8e_vg7m":"提前期(h)","momCreateEdit_CreatedBy_2a800302_uan1":"创建人","momCreateEdit_CreatedOn_2a800302_27vk":"创建时间","momCreateEdit_LastChangedBy_2a800302_nr2v":"最后修改人","momCreateEdit_LastChangedOn_2a800302_23lm":"最后修改时间"}};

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
          const versionKey = "sytqqlist/" + langCode + ".json";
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
