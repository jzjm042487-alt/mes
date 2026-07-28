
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyjhcn-front/dgmomglhqyjhcnlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momLowerLimitWallThickness_4a5641b4_99tl":"壁厚下限值","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/bed6e846-70fb-4d3b-9b9d-f32196979e66":"主键","QueryScheme/query-scheme-1/bed6e846-70fb-4d3b-9b9d-f32196979e66/placeHolder":"","QueryScheme/query-scheme-1/250e359f-8bc8-4ada-b4f6-d7b6586501d7":"版本","QueryScheme/query-scheme-1/250e359f-8bc8-4ada-b4f6-d7b6586501d7/placeHolder":"","QueryScheme/query-scheme-1/4a5641b4-ff7e-4100-a52e-822c968f59b5":"壁厚范围","QueryScheme/query-scheme-1/4a5641b4-ff7e-4100-a52e-822c968f59b5/placeHolder":"","QueryScheme/query-scheme-1/8273557b-7090-4249-971c-23a7398579c6":"下限值比较符","QueryScheme/query-scheme-1/8273557b-7090-4249-971c-23a7398579c6/placeHolder":"","QueryScheme/query-scheme-1/8273557b-7090-4249-971c-23a7398579c6/control/enumValues/0":"＞","QueryScheme/query-scheme-1/8273557b-7090-4249-971c-23a7398579c6/control/enumValues/1":"≥","QueryScheme/query-scheme-1/6afcc116-2183-4629-b130-6aa6eb294f4d":"壁厚上限值","QueryScheme/query-scheme-1/6afcc116-2183-4629-b130-6aa6eb294f4d/placeHolder":"","QueryScheme/query-scheme-1/81ea2b85-ff7c-4efd-b740-e87ca250b96d":"上限值比较符","QueryScheme/query-scheme-1/81ea2b85-ff7c-4efd-b740-e87ca250b96d/placeHolder":"","QueryScheme/query-scheme-1/81ea2b85-ff7c-4efd-b740-e87ca250b96d/control/enumValues/0":"＜","QueryScheme/query-scheme-1/81ea2b85-ff7c-4efd-b740-e87ca250b96d/control/enumValues/1":"≤","QueryScheme/query-scheme-1/25572a09-a804-4f2b-b0af-e027520c011f":"头数","QueryScheme/query-scheme-1/25572a09-a804-4f2b-b0af-e027520c011f/placeHolder":"","QueryScheme/query-scheme-1/00ac0bcb-e6cc-4378-aeef-6c9640f0f516":"单头焊接时间","QueryScheme/query-scheme-1/00ac0bcb-e6cc-4378-aeef-6c9640f0f516/placeHolder":"","QueryScheme/query-scheme-1/03dae228-fd73-49e8-ba6a-13328685d19c":"数据状态","QueryScheme/query-scheme-1/03dae228-fd73-49e8-ba6a-13328685d19c/placeHolder":"","QueryScheme/query-scheme-1/03dae228-fd73-49e8-ba6a-13328685d19c/control/enumValues/true":"true","QueryScheme/query-scheme-1/03dae228-fd73-49e8-ba6a-13328685d19c/control/enumValues/false":"false","QueryScheme/query-scheme-1/195da0d0-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/195da0d0-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/195da0d0-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/195da0d0-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/195da0d0-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/195da0d0-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/195da0d0-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/195da0d0-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/b8ae9ef7-0e6d-4318-acad-0d580e4dd85f":"壁厚范围","QueryScheme/query-scheme-1/b8ae9ef7-0e6d-4318-acad-0d580e4dd85f/placeHolder":"","QueryScheme/query-scheme-1/c50141ab-a412-4d5c-afce-e17b2cf63930":"外径范围","QueryScheme/query-scheme-1/c50141ab-a412-4d5c-afce-e17b2cf63930/placeHolder":"","QueryScheme/query-scheme-1/b2167e63-e098-4cca-97b0-51698c3cb75e":"外径范围下限","QueryScheme/query-scheme-1/b2167e63-e098-4cca-97b0-51698c3cb75e/placeHolder":"","QueryScheme/query-scheme-1/9a95330d-3c19-477d-8315-2d67d060eba9":"外径范围上限","QueryScheme/query-scheme-1/9a95330d-3c19-477d-8315-2d67d060eba9/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"机焊产能列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","modalcontainer_9528":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_2fdd9540_4nde":"线别","GridField/momLineType_2fdd9540_4nde/enumData/0":"自动线","GridField/momLineType_2fdd9540_4nde/enumData/1":"手工线","momProcessingType_7c6bf68a_8biu":"加工类别","GridField/momProcessingType_7c6bf68a_8biu/enumData/0":"机焊","GridField/momProcessingType_7c6bf68a_8biu/enumData/1":"手氩","momWallThicknessRange_b8ae9ef7_6eua":"壁厚范围","outerDiameterRange_c50141ab_isww":"外径范围","momHeadNumber_25572a09_uf3v":"7跨组队焊（单机）头数","momSingleHeadWeldTime_00ac0bcb_g9ot":"单头焊接时间(s)","momCreateEdit_CreatedBy_195da0d0_d433":"创建人","momCreateEdit_CreatedOn_195da0d0_za8p":"创建时间","momCreateEdit_LastChangedBy_195da0d0_iwut":"最后修改人","momCreateEdit_LastChangedOn_195da0d0_p2en":"最后修改时间"}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyjhcn-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyjhcnlist/" + langCode + ".json";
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
