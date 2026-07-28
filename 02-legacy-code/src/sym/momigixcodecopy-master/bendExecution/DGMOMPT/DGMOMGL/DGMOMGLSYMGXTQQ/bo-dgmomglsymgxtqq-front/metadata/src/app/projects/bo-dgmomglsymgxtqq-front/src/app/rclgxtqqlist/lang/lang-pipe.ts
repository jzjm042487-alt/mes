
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/rclgxtqqlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/061e9780-98b8-4662-adbf-e9d7bf065950":"主键","QueryScheme/query-scheme-1/061e9780-98b8-4662-adbf-e9d7bf065950/placeHolder":"","QueryScheme/query-scheme-1/6d2b72f4-4f86-4b5b-8b1a-20da752866fe":"版本","QueryScheme/query-scheme-1/6d2b72f4-4f86-4b5b-8b1a-20da752866fe/placeHolder":"","QueryScheme/query-scheme-1/087b4fb0-4ef7-43e9-9bb3-318f358f0899":"材质","QueryScheme/query-scheme-1/087b4fb0-4ef7-43e9-9bb3-318f358f0899/placeHolder":"","QueryScheme/query-scheme-1/918798e9-c4a6-4c9a-9988-5f837b544aaa":"壁厚范围","QueryScheme/query-scheme-1/918798e9-c4a6-4c9a-9988-5f837b544aaa/placeHolder":"","QueryScheme/query-scheme-1/6eb462cc-4114-4efa-bb13-a75f71ec1f42":"壁厚下限值","QueryScheme/query-scheme-1/6eb462cc-4114-4efa-bb13-a75f71ec1f42/placeHolder":"","QueryScheme/query-scheme-1/540fd239-8f76-4ced-9424-1c8775bfcdc7":"壁厚上限值比较符","QueryScheme/query-scheme-1/540fd239-8f76-4ced-9424-1c8775bfcdc7/placeHolder":"","QueryScheme/query-scheme-1/540fd239-8f76-4ced-9424-1c8775bfcdc7/control/enumValues/0":"<","QueryScheme/query-scheme-1/540fd239-8f76-4ced-9424-1c8775bfcdc7/control/enumValues/1":"≤","QueryScheme/query-scheme-1/807d83b8-b33f-4f40-93ee-99ba83515e62":"壁厚下限值比较符","QueryScheme/query-scheme-1/807d83b8-b33f-4f40-93ee-99ba83515e62/placeHolder":"","QueryScheme/query-scheme-1/807d83b8-b33f-4f40-93ee-99ba83515e62/control/enumValues/0":">","QueryScheme/query-scheme-1/807d83b8-b33f-4f40-93ee-99ba83515e62/control/enumValues/1":"≥","QueryScheme/query-scheme-1/eddc3e26-f96f-4623-9c57-8ae69066cad0":"提前期(h)","QueryScheme/query-scheme-1/eddc3e26-f96f-4623-9c57-8ae69066cad0/placeHolder":"","QueryScheme/query-scheme-1/2fd0e0c2-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/2fd0e0c2-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/2fd0e0c2-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/2fd0e0c2-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/2fd0e0c2-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/2fd0e0c2-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/2fd0e0c2-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/2fd0e0c2-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/276861be-5ad7-415d-910f-7c92261c0a4c":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/276861be-5ad7-415d-910f-7c92261c0a4c/placeHolder":"","QueryScheme/query-scheme-1/276861be-5ad7-415d-910f-7c92261c0a4c/control/enumValues/true":"true","QueryScheme/query-scheme-1/276861be-5ad7-415d-910f-7c92261c0a4c/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"热处理工序提前期列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_3841":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_087b4fb0_0voh":"材质","momWallThickrange_8fc598e9_gb8i":"壁厚范围","momLeadTime_eddc3e26_06yy":"提前期(h)","momCreateEdit_CreatedBy_2fd0e0c2_zu6r":"创建人","momCreateEdit_CreatedOn_2fd0e0c2_9a4u":"创建时间","momCreateEdit_LastChangedBy_2fd0e0c2_f6c9":"最后修改人","momCreateEdit_LastChangedOn_2fd0e0c2_1h18":"最后修改时间"}};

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
          const versionKey = "rclgxtqqlist/" + langCode + ".json";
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
