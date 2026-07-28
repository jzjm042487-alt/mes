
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/ybgxtqqlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/69a63440-9935-4104-a0aa-6a3feaaaef25":"主键","QueryScheme/query-scheme-1/69a63440-9935-4104-a0aa-6a3feaaaef25/placeHolder":"","QueryScheme/query-scheme-1/1e9e0cce-bc60-447f-a4b1-3857bebac373":"版本","QueryScheme/query-scheme-1/1e9e0cce-bc60-447f-a4b1-3857bebac373/placeHolder":"","QueryScheme/query-scheme-1/667436c9-5149-4c34-af03-f6fe2a1246b3":"材质","QueryScheme/query-scheme-1/667436c9-5149-4c34-af03-f6fe2a1246b3/placeHolder":"","QueryScheme/query-scheme-1/eb61325c-4955-4041-ac76-52a38e88bceb":"壁厚范围","QueryScheme/query-scheme-1/eb61325c-4955-4041-ac76-52a38e88bceb/placeHolder":"","QueryScheme/query-scheme-1/4b55b77f-dc42-4789-ba88-9b6a22e54c9b":"壁厚下限值","QueryScheme/query-scheme-1/4b55b77f-dc42-4789-ba88-9b6a22e54c9b/placeHolder":"","QueryScheme/query-scheme-1/c7d44c16-3786-455d-b0a3-860316f73417":"壁厚上限值比较符","QueryScheme/query-scheme-1/c7d44c16-3786-455d-b0a3-860316f73417/placeHolder":"","QueryScheme/query-scheme-1/c7d44c16-3786-455d-b0a3-860316f73417/control/enumValues/0":"<","QueryScheme/query-scheme-1/c7d44c16-3786-455d-b0a3-860316f73417/control/enumValues/1":"≤","QueryScheme/query-scheme-1/34ba7adb-d5c8-45c1-998f-98065ab461d3":"壁厚下限值比较符","QueryScheme/query-scheme-1/34ba7adb-d5c8-45c1-998f-98065ab461d3/placeHolder":"","QueryScheme/query-scheme-1/34ba7adb-d5c8-45c1-998f-98065ab461d3/control/enumValues/0":">","QueryScheme/query-scheme-1/34ba7adb-d5c8-45c1-998f-98065ab461d3/control/enumValues/1":"≥","QueryScheme/query-scheme-1/5f783511-31b2-46af-9545-d4c4e60a4e70":"提前期(h)","QueryScheme/query-scheme-1/5f783511-31b2-46af-9545-d4c4e60a4e70/placeHolder":"","QueryScheme/query-scheme-1/47f51207-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/47f51207-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/47f51207-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/47f51207-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/47f51207-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/47f51207-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/47f51207-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/47f51207-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/6338a3ea-6a39-4a67-86fe-34a989aadbb5":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/6338a3ea-6a39-4a67-86fe-34a989aadbb5/placeHolder":"","QueryScheme/query-scheme-1/6338a3ea-6a39-4a67-86fe-34a989aadbb5/control/enumValues/true":"true","QueryScheme/query-scheme-1/6338a3ea-6a39-4a67-86fe-34a989aadbb5/control/enumValues/false":"false","QueryScheme/query-scheme-1/9218af24-418e-4dcb-b9f6-fdf917ea2536":"壁厚范围","QueryScheme/query-scheme-1/9218af24-418e-4dcb-b9f6-fdf917ea2536/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"油包工序提前期列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","modalcontainer_7019":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialnew_667436c9_wwwy":"材质","momWallThickrange_9218af24_jo0r":"壁厚范围","momLeadTime_5f783511_8ips":"提前期(h)","momCreateEdit_CreatedBy_47f51207_fz5s":"创建人","momCreateEdit_CreatedOn_47f51207_adm2":"创建时间","momCreateEdit_LastChangedBy_47f51207_cy5m":"最后修改人","momCreateEdit_LastChangedOn_47f51207_oe3t":"最后修改时间"}};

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
          const versionKey = "ybgxtqqlist/" + langCode + ".json";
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
