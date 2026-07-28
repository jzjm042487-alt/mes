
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysczxbzbg-front/majorprocessmanagementlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"currentMajorProcess_4a0d1738_ni64":"当前大工序","QueryScheme/query-scheme-1/9dc9fd67-ae6b-4c4f-ab79-b79c27145d98":"零件计划时间","QueryScheme/query-scheme-1/9dc9fd67-ae6b-4c4f-ab79-b79c27145d98/placeHolder":"","componentPlanTime_9dc9fd67_dlvw":"零件计划时间","planStatus_9b2c22ed_6nc0":"计划状态","GridField/planStatus_9b2c22ed_6nc0/enumData/a":"未开始","GridField/planStatus_9b2c22ed_6nc0/enumData/b":"已开始","GridField/planStatus_9b2c22ed_6nc0/enumData/c":"已完成","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/d99b69d4-96d7-4c37-be0f-92a437e70000":"ID","QueryScheme/query-scheme-1/d99b69d4-96d7-4c37-be0f-92a437e70000/placeHolder":"","QueryScheme/query-scheme-1/9789d702-3458-42e2-a1f6-2c25e7d5c831":"厂区","QueryScheme/query-scheme-1/9789d702-3458-42e2-a1f6-2c25e7d5c831/placeHolder":"","QueryScheme/query-scheme-1/9a65946f-b324-41d3-9c2c-58e13ffb5b43":"工号","QueryScheme/query-scheme-1/9a65946f-b324-41d3-9c2c-58e13ffb5b43/placeHolder":"","QueryScheme/query-scheme-1/f918fee3-7fa3-4012-8cbe-49738f17ea46":"流程号","QueryScheme/query-scheme-1/f918fee3-7fa3-4012-8cbe-49738f17ea46/placeHolder":"","QueryScheme/query-scheme-1/f70600bd-7093-4275-8355-7ea63165f01e":"部件图号","QueryScheme/query-scheme-1/f70600bd-7093-4275-8355-7ea63165f01e/placeHolder":"","QueryScheme/query-scheme-1/3446c320-a5c8-4f59-b5a4-aa702a323e44":"零件图号","QueryScheme/query-scheme-1/3446c320-a5c8-4f59-b5a4-aa702a323e44/placeHolder":"","QueryScheme/query-scheme-1/1c762653-52a8-4cbb-953b-a00b7917dc29":"工序数量","QueryScheme/query-scheme-1/1c762653-52a8-4cbb-953b-a00b7917dc29/placeHolder":"","QueryScheme/query-scheme-1/71c760f1-b68b-4e55-bf70-4f8b0f604464":"已下发数量","QueryScheme/query-scheme-1/71c760f1-b68b-4e55-bf70-4f8b0f604464/placeHolder":"","QueryScheme/query-scheme-1/4a0d1738-6c04-4e5f-b732-42695489342b":"当前大工序","QueryScheme/query-scheme-1/4a0d1738-6c04-4e5f-b732-42695489342b/placeHolder":"","QueryScheme/query-scheme-1/5ac206ca-31a2-40b6-8705-13b576aa61b8":"当前工序明细","QueryScheme/query-scheme-1/5ac206ca-31a2-40b6-8705-13b576aa61b8/placeHolder":"","QueryScheme/query-scheme-1/fa748c29-b096-4c16-a537-684ff988ac38":"计划时间","QueryScheme/query-scheme-1/fa748c29-b096-4c16-a537-684ff988ac38/placeHolder":"","QueryScheme/query-scheme-1/cc85c780-ee2c-4140-a7cc-65227af1f26e":"总工时","QueryScheme/query-scheme-1/cc85c780-ee2c-4140-a7cc-65227af1f26e/placeHolder":"","QueryScheme/query-scheme-1/1c5ea021-0705-405a-a55a-a2e76667670b":"提交工时","QueryScheme/query-scheme-1/1c5ea021-0705-405a-a55a-a2e76667670b/placeHolder":"","QueryScheme/query-scheme-1/9b2c22ed-18eb-4ce7-9822-2376843217e3":"计划状态","QueryScheme/query-scheme-1/9b2c22ed-18eb-4ce7-9822-2376843217e3/placeHolder":"","QueryScheme/query-scheme-1/9b2c22ed-18eb-4ce7-9822-2376843217e3/control/enumValues/a":"未开始","QueryScheme/query-scheme-1/9b2c22ed-18eb-4ce7-9822-2376843217e3/control/enumValues/b":"已开始","QueryScheme/query-scheme-1/9b2c22ed-18eb-4ce7-9822-2376843217e3/control/enumValues/c":"已完成","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"大工序管理页面","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momFactoryArea_9789d702_dx64":"厂区","momJobNumber_9a65946f_ebwu":"工号","momProcessNumber_f918fee3_fsrw":"流程号","momPartDrawingNumber_f70600bd_vb00":"部件图号","componentDrawingNumber_3446c320_mlvi":"零件图号","momProcessesCount_1c762653_lxcw":"工序数量","momIssuedCount_71c760f1_moft":"已下发数量","currentProcessDetails_5ac206ca_99bg":"当前工序明细","partPlanTime_fa748c29_pekb":"部件计划时间","totalWorkingHours_cc85c780_ezrj":"总工时","submitWorkingHours_1c5ea021_j4zj":"提交工时"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysczxbzbg-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "majorprocessmanagementlist/" + langCode + ".json";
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
