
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/hqydictionary/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momCreateEdit_CreatedById_1ea8badf_b70n":"创建人ID","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"字典管理","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","right-data-grid-component-ref":"","modalcontainer_8557":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-57h2":"","list-filter-57h2":"","ListFilter/list-filter-57h2/33cf995e-dae0-4e0d-93b5-7177cd8778e9":"字典编号","ListFilter/list-filter-57h2/33cf995e-dae0-4e0d-93b5-7177cd8778e9/placeHolder":"","ListFilter/list-filter-57h2/6183521f-e7e8-4765-abf8-8934722e0dba":"字典名称","ListFilter/list-filter-57h2/6183521f-e7e8-4765-abf8-8934722e0dba/placeHolder":"","ListFilter/list-filter-57h2/69b6198d-6f66-4eaa-82a6-71346b27be45":"字典类型","ListFilter/list-filter-57h2/69b6198d-6f66-4eaa-82a6-71346b27be45/placeHolder":"","ListFilter/list-filter-57h2/273c5639-c79e-49c5-80f5-6f5f43154940":"字典状态","ListFilter/list-filter-57h2/273c5639-c79e-49c5-80f5-6f5f43154940/placeHolder":"","ListFilter/list-filter-57h2/273c5639-c79e-49c5-80f5-6f5f43154940/control/enumValues/0":"启用","ListFilter/list-filter-57h2/273c5639-c79e-49c5-80f5-6f5f43154940/control/enumValues/1":"停用","ListFilter/list-filter-57h2/clearSelectedText":"清空筛选","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","dictionaryNumber_33cf995e_2rt4":"字典编号","dictionaryName_6183521f_1n40":"字典名称","dictionaryType_69b6198d_723s":"字典类型","dictionaryRemark_54f61362_twc5":"备注","momCreateEdit_CreatedBy_4f4c4b93_vk0s":"创建人","momCreateEdit_CreatedOn_4f4c4b93_h6be":"创建时间","momCreateEdit_LastChangedBy_4f4c4b93_m9re":"最后修改人","momCreateEdit_LastChangedOn_4f4c4b93_1gc3":"最后修改时间","dictionaryStatus_273c5639_f1hv":"字典状态","GridField/dictionaryStatus_273c5639_f1hv/enumData/0":"启用","GridField/dictionaryStatus_273c5639_f1hv/enumData/1":"停用","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","dictionaryCode_1cccff18_be70":"字典编码","dictionaryTip_a013aa1d_vzi7":"字典标签","dictionaryKey_1b1ef5bb_7gb1":"字典键值","dictionarySort_2e32018a_ml7t":"字典排序","momCreateEdit_CreatedBy_1ea8badf_j8tb":"创建人","momCreateEdit_CreatedOn_1ea8badf_9je6":"创建时间","momCreateEdit_LastChangedBy_1ea8badf_c7ku":"最后修改人","momCreateEdit_LastChangedOn_1ea8badf_ceh6":"最后修改时间","modalcontainer_8557_hqydictionarycard_root-component":"","modalcontainer_8557_hqydictionarycard_root-layout":"","modalcontainer_8557_hqydictionarycard_page-header":"","modalcontainer_8557_hqydictionarycard_header-nav":"","modalcontainer_8557_hqydictionarycard_header-title-container":"","modalcontainer_8557_hqydictionarycard_page-header-title":"","modalcontainer_8557_hqydictionarycard_title":"字典管理维护","modalcontainer_8557_hqydictionarycard_page-header-toolbar":"","modalcontainer_8557_hqydictionarycard_button-add":"新增","modalcontainer_8557_hqydictionarycard_button-edit":"编辑","modalcontainer_8557_hqydictionarycard_button-save":"保存","modalcontainer_8557_hqydictionarycard_button-cancel":"取消","modalcontainer_8557_hqydictionarycard_main-container":"","modalcontainer_8557_hqydictionarycard_like-card-container":"","modalcontainer_8557_hqydictionarycard_basic-form-component-ref":"","modalcontainer_8557_hqydictionarycard_detail-container":"","modalcontainer_8557_hqydictionarycard_detail-section":"","modalcontainer_8557_hqydictionarycard_Section/detail-section/mainTitle":"","modalcontainer_8557_hqydictionarycard_Section/detail-section/subTitle":"","modalcontainer_8557_hqydictionarycard_detail-tab":"","modalcontainer_8557_hqydictionarycard_dgmomglhqyzdsj-tab-page":"字典数据","modalcontainer_8557_hqydictionarycard_dgmomglhqyzdsj-component-ref":"","modalcontainer_8557_hqydictionarycard_dgmomglhqyzdsj-tab-toolbar":"","modalcontainer_8557_hqydictionarycard_dgmomglhqyzdsjAddButton":"新增","modalcontainer_8557_hqydictionarycard_dgmomglhqyzdsjRemoveButton":"删除","modalcontainer_8557_hqydictionarycard_basic-form-component":"","modalcontainer_8557_hqydictionarycard_basic-form-section":"","modalcontainer_8557_hqydictionarycard_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_8557_hqydictionarycard_Section/basic-form-section/subTitle":"","modalcontainer_8557_hqydictionarycard_basic-form-layout":"","modalcontainer_8557_hqydictionarycard_dictionaryNumber_67e7a6b5_hysr":"字典编号","modalcontainer_8557_hqydictionarycard_TextBox/dictionaryNumber_67e7a6b5_hysr/placeHolder":"","modalcontainer_8557_hqydictionarycard_dictionaryName_220c5fe1_ha5j":"字典名称","modalcontainer_8557_hqydictionarycard_TextBox/dictionaryName_220c5fe1_ha5j/placeHolder":"","modalcontainer_8557_hqydictionarycard_dictionaryType_e112e81c_y485":"字典类型","modalcontainer_8557_hqydictionarycard_TextBox/dictionaryType_e112e81c_y485/placeHolder":"","modalcontainer_8557_hqydictionarycard_dictionaryRemark_377d3b17_g36m":"备注","modalcontainer_8557_hqydictionarycard_TextBox/dictionaryRemark_377d3b17_g36m/placeHolder":"","modalcontainer_8557_hqydictionarycard_dictionaryStatus_2a3e6372_10cw":"字典状态","modalcontainer_8557_hqydictionarycard_EnumField/dictionaryStatus_2a3e6372_10cw/placeHolder":"","modalcontainer_8557_hqydictionarycard_EnumField/dictionaryStatus_2a3e6372_10cw/enumData/0":"启用","modalcontainer_8557_hqydictionarycard_EnumField/dictionaryStatus_2a3e6372_10cw/enumData/1":"停用","modalcontainer_8557_hqydictionarycard_dgmomglhqyzdsj-component":"","modalcontainer_8557_hqydictionarycard_dgmomglhqyzdsj-component-layout":"","modalcontainer_8557_hqydictionarycard_dataGrid_dgmomglhqyzdsj":"","modalcontainer_8557_hqydictionarycard_DataGrid/dataGrid_dgmomglhqyzdsj/lineNumberTitle":"","modalcontainer_8557_hqydictionarycard_DataGrid/dataGrid_dgmomglhqyzdsj/OperateEditButton":"编辑","modalcontainer_8557_hqydictionarycard_DataGrid/dataGrid_dgmomglhqyzdsj/OperateDeleteButton":"删除","modalcontainer_8557_hqydictionarycard_DataGrid/dataGrid_dgmomglhqyzdsj/OperateColumn":"操作","modalcontainer_8557_hqydictionarycard_dictionaryCode_7cc6d833_h99k":"字典编码","modalcontainer_8557_hqydictionarycard_GridField/dictionaryCode_7cc6d833_h99k/editor/dictionaryCode_7cc6d833_u7ca":"字典编码","modalcontainer_8557_hqydictionarycard_GridField/dictionaryCode_7cc6d833_h99k/editor/TextBox/dictionaryCode_7cc6d833_u7ca/placeHolder":"","modalcontainer_8557_hqydictionarycard_dictionaryTip_df09d429_zxiq":"字典标签","modalcontainer_8557_hqydictionarycard_GridField/dictionaryTip_df09d429_zxiq/editor/dictionaryTip_df09d429_h3fj":"字典标签","modalcontainer_8557_hqydictionarycard_GridField/dictionaryTip_df09d429_zxiq/editor/TextBox/dictionaryTip_df09d429_h3fj/placeHolder":"","modalcontainer_8557_hqydictionarycard_dictionaryKey_83a55aae_8f3w":"字典键值","modalcontainer_8557_hqydictionarycard_GridField/dictionaryKey_83a55aae_8f3w/editor/dictionaryKey_83a55aae_wjde":"字典键值","modalcontainer_8557_hqydictionarycard_GridField/dictionaryKey_83a55aae_8f3w/editor/TextBox/dictionaryKey_83a55aae_wjde/placeHolder":"","modalcontainer_8557_hqydictionarycard_dictionarySort_64f10594_yvcj":"字典排序","modalcontainer_8557_hqydictionarycard_GridField/dictionarySort_64f10594_yvcj/editor/dictionarySort_64f10594_ib9p":"字典排序","modalcontainer_8557_hqydictionarycard_GridField/dictionarySort_64f10594_yvcj/editor/TextBox/dictionarySort_64f10594_ib9p/placeHolder":""}};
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
          const versionKey = "hqydictionary/" + langCode + ".json";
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
