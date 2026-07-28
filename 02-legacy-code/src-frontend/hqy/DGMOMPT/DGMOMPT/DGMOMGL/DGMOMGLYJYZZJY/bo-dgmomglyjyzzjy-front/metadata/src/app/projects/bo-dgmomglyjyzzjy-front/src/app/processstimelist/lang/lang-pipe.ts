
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/processstimelist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/834a7b98-f25e-40ee-a78f-c40aa83a52a6":"主键","QueryScheme/query-scheme-1/834a7b98-f25e-40ee-a78f-c40aa83a52a6/placeHolder":"","QueryScheme/query-scheme-1/b5cee439-506b-437a-af1d-a97c6406d878":"版本","QueryScheme/query-scheme-1/b5cee439-506b-437a-af1d-a97c6406d878/placeHolder":"","QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665":"工序名称","QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/placeHolder":"","QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/0":"机焊","QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/1":"手氩","QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/2":"机弯单R","QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/3":"机弯双R","QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/4":"手弯","QueryScheme/query-scheme-1/f983d68f-02e9-4049-8bc2-1133913f5665/control/enumValues/5":"装配","QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56":"工序类型","QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56/placeHolder":"","QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56/control/enumValues/0":"人工工序","QueryScheme/query-scheme-1/0675c360-44bd-4ef1-97b9-10af8cf4ed56/control/enumValues/1":"设备工序","QueryScheme/query-scheme-1/0cdfd411-0b55-4f32-89f7-08d0e329a966":"设备台数","QueryScheme/query-scheme-1/0cdfd411-0b55-4f32-89f7-08d0e329a966/placeHolder":"","QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da":"班次","QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/placeHolder":"","QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/control/enumValues/0":"一班","QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/control/enumValues/1":"两班","QueryScheme/query-scheme-1/cf93b6ed-d48f-43d7-8c35-14939c4d92da/control/enumValues/2":"三班","QueryScheme/query-scheme-1/c4318c87-6355-4363-a908-cbd8705c1e18":"每班时间","QueryScheme/query-scheme-1/c4318c87-6355-4363-a908-cbd8705c1e18/placeHolder":"","QueryScheme/query-scheme-1/9f73acf2-fabf-47fa-a067-625b01f8070b":"班组数量","QueryScheme/query-scheme-1/9f73acf2-fabf-47fa-a067-625b01f8070b/placeHolder":"","QueryScheme/query-scheme-1/a15f2222-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/a15f2222-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/a15f2222-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/a15f2222-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/a15f2222-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/a15f2222-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/a15f2222-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/a15f2222-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/1de78ccf-63ee-4e4d-ab4e-cb2a1e0552bb":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/1de78ccf-63ee-4e4d-ab4e-cb2a1e0552bb/placeHolder":"","QueryScheme/query-scheme-1/1de78ccf-63ee-4e4d-ab4e-cb2a1e0552bb/control/enumValues/true":"true","QueryScheme/query-scheme-1/1de78ccf-63ee-4e4d-ab4e-cb2a1e0552bb/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工序可用时间维护列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_9300":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","processName_f983d68f_kepw":"工序名称","GridField/processName_f983d68f_kepw/enumData/0":"机焊","GridField/processName_f983d68f_kepw/enumData/1":"手氩","GridField/processName_f983d68f_kepw/enumData/2":"机弯单R","GridField/processName_f983d68f_kepw/enumData/3":"机弯双R","GridField/processName_f983d68f_kepw/enumData/4":"手弯","GridField/processName_f983d68f_kepw/enumData/5":"装配","processType_0675c360_s98e":"工序类型","GridField/processType_0675c360_s98e/enumData/0":"人工工序","GridField/processType_0675c360_s98e/enumData/1":"设备工序","numberOfDevices_0cdfd411_lgcb":"设备台数","classes_cf93b6ed_2k2u":"班次","GridField/classes_cf93b6ed_2k2u/enumData/0":"一班","GridField/classes_cf93b6ed_2k2u/enumData/1":"两班","GridField/classes_cf93b6ed_2k2u/enumData/2":"三班","classesTime_c4318c87_epfm":"每班时间","classesNumber_9f73acf2_vzzo":"班组数量","modalcontainer_9300_processstimecard_root-component":"","modalcontainer_9300_processstimecard_root-layout":"","modalcontainer_9300_processstimecard_page-layout":"","modalcontainer_9300_processstimecard_page-container":"","modalcontainer_9300_processstimecard_page-header":"","modalcontainer_9300_processstimecard_header-nav":"","modalcontainer_9300_processstimecard_header-title-container":"","modalcontainer_9300_processstimecard_page-header-title":"","modalcontainer_9300_processstimecard_title":"工序可用时间维护卡片","modalcontainer_9300_processstimecard_page-header-toolbar":"","modalcontainer_9300_processstimecard_button-add":"新增","modalcontainer_9300_processstimecard_button-edit":"编辑","modalcontainer_9300_processstimecard_basic-form-component-ref":"","modalcontainer_9300_processstimecard_footer-buttons":"","modalcontainer_9300_processstimecard_button-save":"保存","modalcontainer_9300_processstimecard_button-cancel":"取消","modalcontainer_9300_processstimecard_basic-form-component":"","modalcontainer_9300_processstimecard_basic-form-section":"","modalcontainer_9300_processstimecard_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_9300_processstimecard_Section/basic-form-section/subTitle":"","modalcontainer_9300_processstimecard_basic-form-layout":"","modalcontainer_9300_processstimecard_processName_81d8d326_d2g3":"工序名称","modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/placeHolder":"","modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/0":"机焊","modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/1":"手氩","modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/2":"机弯单R","modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/3":"机弯双R","modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/4":"手弯","modalcontainer_9300_processstimecard_EnumField/processName_81d8d326_d2g3/enumData/5":"装配","modalcontainer_9300_processstimecard_processType_9bc7f694_e592":"工序类型","modalcontainer_9300_processstimecard_EnumField/processType_9bc7f694_e592/placeHolder":"","modalcontainer_9300_processstimecard_EnumField/processType_9bc7f694_e592/enumData/0":"人工工序","modalcontainer_9300_processstimecard_EnumField/processType_9bc7f694_e592/enumData/1":"设备工序","modalcontainer_9300_processstimecard_classesTime_76daa87a_d3e4":"每班时间","modalcontainer_9300_processstimecard_NumberSpinner/classesTime_76daa87a_d3e4/placeHolder":"","modalcontainer_9300_processstimecard_numberOfDevices_2e948b09_f361":"设备台数","modalcontainer_9300_processstimecard_NumberSpinner/numberOfDevices_2e948b09_f361/placeHolder":"","modalcontainer_9300_processstimecard_classes_8f1a7274_c9qw":"班次","modalcontainer_9300_processstimecard_EnumField/classes_8f1a7274_c9qw/placeHolder":"","modalcontainer_9300_processstimecard_EnumField/classes_8f1a7274_c9qw/enumData/0":"一班","modalcontainer_9300_processstimecard_EnumField/classes_8f1a7274_c9qw/enumData/1":"两班","modalcontainer_9300_processstimecard_EnumField/classes_8f1a7274_c9qw/enumData/2":"三班","modalcontainer_9300_processstimecard_classesNumber_644ef05b_iqws":"班组数量","modalcontainer_9300_processstimecard_NumberSpinner/classesNumber_644ef05b_iqws/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "processstimelist/" + langCode + ".json";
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
