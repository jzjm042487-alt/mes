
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/workshoppromainwh/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"standardProCode_1de9bc85_6cle":"标准工序编码","standardProName_8555b858_aozr":"标准工序名称","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"车间工序维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","right-data-grid-component-ref":"","modalcontainer_3991":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-m1gj":"","list-filter-m1gj":"","ListFilter/list-filter-m1gj/57279468-a886-4d60-bf29-a7f7841ead96":"工序编码","ListFilter/list-filter-m1gj/57279468-a886-4d60-bf29-a7f7841ead96/placeHolder":"","ListFilter/list-filter-m1gj/2d924233-2ce1-4e00-a8ee-5b790afe14ea":"工序名称","ListFilter/list-filter-m1gj/2d924233-2ce1-4e00-a8ee-5b790afe14ea/placeHolder":"","ListFilter/list-filter-m1gj/clearSelectedText":"清空筛选","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","processCode_57279468_i7vf":"工序编码","processName_2d924233_xt33":"工序名称","workHourMin_cc0f0f3a_av5g":"工时公分","workHourMincoefficient_24309f5b_21c9":"工时公分系数","momCreateEdit_CreatedBy_d5283599_wj33":"创建人","momCreateEdit_CreatedOn_d5283599_swx6":"创建时间","momCreateEdit_LastChangedBy_d5283599_aw6a":"最后修改人","momCreateEdit_LastChangedOn_d5283599_7a8e":"最后修改时间","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","standArdWH_StandArdWH_MomProcessName_f7b6ccdc_c7ll":"工序名称","standArdWH_StandArdWH_MomProcessCode_d9ac5683_gw0y":"工序编码","momCreateEdit_CreatedBy_380643b3_0ow4":"创建人","momCreateEdit_CreatedOn_380643b3_98ly":"创建时间","momCreateEdit_LastChangedBy_380643b3_gvr9":"最后修改人","momCreateEdit_LastChangedOn_380643b3_74r2":"最后修改时间","modalcontainer_3991_workprocessmaincard_standardProCode_258e55a9_wmts":"标准工序编码","modalcontainer_3991_workprocessmaincard_GridField/standardProCode_258e55a9_wmts/editor/standardProCode_258e55a9_g94j":"标准工序编码","modalcontainer_3991_workprocessmaincard_GridField/standardProCode_258e55a9_wmts/editor/TextBox/standardProCode_258e55a9_g94j/placeHolder":"","modalcontainer_3991_workprocessmaincard_standardProName_6e724192_zrq5":"标准工序名称","modalcontainer_3991_workprocessmaincard_GridField/standardProName_6e724192_zrq5/editor/standardProName_6e724192_bq6j":"标准工序名称","modalcontainer_3991_workprocessmaincard_GridField/standardProName_6e724192_zrq5/editor/TextBox/standardProName_6e724192_bq6j/placeHolder":"","modalcontainer_3991_workprocessmaincard_GridField/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci/editor/TextBox/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h/placeHolder":"","modalcontainer_3991_workprocessmaincard_root-component":"","modalcontainer_3991_workprocessmaincard_root-layout":"","modalcontainer_3991_workprocessmaincard_page-header":"","modalcontainer_3991_workprocessmaincard_header-nav":"","modalcontainer_3991_workprocessmaincard_header-title-container":"","modalcontainer_3991_workprocessmaincard_page-header-title":"","modalcontainer_3991_workprocessmaincard_title":"车间工序维护卡片","modalcontainer_3991_workprocessmaincard_page-header-toolbar":"","modalcontainer_3991_workprocessmaincard_button-add":"新增","modalcontainer_3991_workprocessmaincard_button-edit":"编辑","modalcontainer_3991_workprocessmaincard_button-save":"保存","modalcontainer_3991_workprocessmaincard_button-cancel":"取消","modalcontainer_3991_workprocessmaincard_main-container":"","modalcontainer_3991_workprocessmaincard_like-card-container":"","modalcontainer_3991_workprocessmaincard_basic-form-component-ref":"","modalcontainer_3991_workprocessmaincard_detail-container":"","modalcontainer_3991_workprocessmaincard_detail-section":"","modalcontainer_3991_workprocessmaincard_Section/detail-section/mainTitle":"","modalcontainer_3991_workprocessmaincard_Section/detail-section/subTitle":"","modalcontainer_3991_workprocessmaincard_detail-tab":"","modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhs-tab-page":"车间维护子表","modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhs-component-ref":"","modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhs-tab-toolbar":"","modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhsAddButton":"新增","modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhsRemoveButton":"删除","modalcontainer_3991_workprocessmaincard_basic-form-component":"","modalcontainer_3991_workprocessmaincard_basic-form-section":"","modalcontainer_3991_workprocessmaincard_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_3991_workprocessmaincard_Section/basic-form-section/subTitle":"","modalcontainer_3991_workprocessmaincard_basic-form-layout":"","modalcontainer_3991_workprocessmaincard_processCode_cde951ed_1jp8":"工序编码","modalcontainer_3991_workprocessmaincard_TextBox/processCode_cde951ed_1jp8/placeHolder":"","modalcontainer_3991_workprocessmaincard_processName_a0cf206c_ikpx":"工序名称","modalcontainer_3991_workprocessmaincard_TextBox/processName_a0cf206c_ikpx/placeHolder":"","modalcontainer_3991_workprocessmaincard_workHourMin_c4dea0da_ihz9":"工时公分","modalcontainer_3991_workprocessmaincard_TextBox/workHourMin_c4dea0da_ihz9/placeHolder":"","modalcontainer_3991_workprocessmaincard_workHourMincoefficient_02f8d6b1_qn3s":"工时公分系数","modalcontainer_3991_workprocessmaincard_TextBox/workHourMincoefficient_02f8d6b1_qn3s/placeHolder":"","modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhs-component":"","modalcontainer_3991_workprocessmaincard_dgmomglcjgxwhs-component-layout":"","modalcontainer_3991_workprocessmaincard_dataGrid_dgmomglcjgxwhs":"","modalcontainer_3991_workprocessmaincard_DataGrid/dataGrid_dgmomglcjgxwhs/lineNumberTitle":"","modalcontainer_3991_workprocessmaincard_DataGrid/dataGrid_dgmomglcjgxwhs/OperateEditButton":"编辑","modalcontainer_3991_workprocessmaincard_DataGrid/dataGrid_dgmomglcjgxwhs/OperateDeleteButton":"删除","modalcontainer_3991_workprocessmaincard_DataGrid/dataGrid_dgmomglcjgxwhs/OperateColumn":"操作","modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03":"工序名称","modalcontainer_3991_workprocessmaincard_GridField/standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03/editor/standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me":"工序名称","modalcontainer_3991_workprocessmaincard_GridField/standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03/editor/LookupEdit/standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me/placeHolder":"","modalcontainer_3991_workprocessmaincard_GridField/standArdWH_StandArdWH_MomProcessName_8f060ad0_jb03/editor/LookupEdit/standArdWH_StandArdWH_MomProcessName_8f060ad0_d0me/dialogTitle":"","modalcontainer_3991_workprocessmaincard_standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci":"工序编码","modalcontainer_3991_workprocessmaincard_GridField/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci/editor/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h":"工序编码","modalcontainer_3991_workprocessmaincard_GridField/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci/editor/LookupEdit/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h/placeHolder":"","modalcontainer_3991_workprocessmaincard_GridField/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_nrci/editor/LookupEdit/standArdWH_StandArdWH_MomProcessCode_28ae6a6c_071h/dialogTitle":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "workshoppromainwh/" + langCode + ".json";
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
