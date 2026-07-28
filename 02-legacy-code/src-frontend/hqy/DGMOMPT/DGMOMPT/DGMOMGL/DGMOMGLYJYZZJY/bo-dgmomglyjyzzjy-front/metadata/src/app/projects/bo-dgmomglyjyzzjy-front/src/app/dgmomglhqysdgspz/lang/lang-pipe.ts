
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjy-front/dgmomglhqysdgspz/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"实动工时配置","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","modalcontainer_4102":"","right-data-grid-component-ref":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-p32r":"","list-filter-p32r":"","ListFilter/list-filter-p32r/0ff893b1-e187-45c3-879a-275b1d2f8834":"工厂名称","ListFilter/list-filter-p32r/0ff893b1-e187-45c3-879a-275b1d2f8834/placeHolder":"","ListFilter/list-filter-p32r/e951dade-ee50-4687-b9be-f21354fe8bf1":"工序名称","ListFilter/list-filter-p32r/e951dade-ee50-4687-b9be-f21354fe8bf1/placeHolder":"","ListFilter/list-filter-p32r/clearSelectedText":"清空筛选","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","processName_e951dade_pn4p":"工序名称","processCode_04f46bf0_qziw":"工序编码","workshop_Workshop_MomFactoryName_0ff893b1_56vs":"工厂名称","type_2cc45e74_1zal":"类型","GridField/type_2cc45e74_1zal/enumData/0":"产能计算","GridField/type_2cc45e74_1zal/enumData/1":"工序对比","workingDays_633a999e_rf1r":"工作天数","numberOfWorkers_73aa5f3d_i3o0":"作业人数","dailyWorkingHours_2592cc77_etyr":"每日工时","processGroup_438f03f6_78bo":"工序分组","coefficient1_3b8fc0fe_k6vh":"系数1","coefficient2_28735d05_t6m5":"系数2","coefficient3_5e1b40d7_sfp9":"系数3","momCreateEdit_CreatedBy_a921d269_zipa":"创建人","momCreateEdit_CreatedOn_a921d269_b6wk":"创建时间","momCreateEdit_LastChangedBy_a921d269_wlmz":"最后修改人","momCreateEdit_LastChangedOn_a921d269_qph4":"最后修改时间","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","process_Process_MomProcessName_5e3c4d23_6phw":"工序名称","process_Process_MomProcessCode_acc94e03_1ue7":"工序编码","process_Process_MomProcessContent_7f52bb7c_2p8v":"工序内容","coefficient1_69265b9b_vevd":"系数1","coefficient2_4e1781eb_cqfs":"系数2","momCreateEdit_CreatedBy_d6273fe7_d7rl":"创建人","momCreateEdit_CreatedOn_d6273fe7_7vtw":"创建时间","momCreateEdit_LastChangedBy_d6273fe7_mkgy":"最后修改人","momCreateEdit_LastChangedOn_d6273fe7_4av8":"最后修改时间","modalcontainer_4102_hqysdgspzcard_TextBox/workshop_Workshop_MomFactoryName_e04de722_tjto/placeHolder":"","modalcontainer_4102_hqysdgspzcard_GridField/process_Process_MomProcessName_117412b1_vzbq/editor/TextBox/process_Process_MomProcessName_117412b1_s7g6/placeHolder":"","modalcontainer_4102_hqysdgspzcard_root-component":"","modalcontainer_4102_hqysdgspzcard_root-layout":"","modalcontainer_4102_hqysdgspzcard_page-header":"","modalcontainer_4102_hqysdgspzcard_header-nav":"","modalcontainer_4102_hqysdgspzcard_header-title-container":"","modalcontainer_4102_hqysdgspzcard_page-header-title":"","modalcontainer_4102_hqysdgspzcard_title":"实动工时配置维护","modalcontainer_4102_hqysdgspzcard_page-header-toolbar":"","modalcontainer_4102_hqysdgspzcard_button-add":"新增","modalcontainer_4102_hqysdgspzcard_button-edit":"编辑","modalcontainer_4102_hqysdgspzcard_button-save":"保存","modalcontainer_4102_hqysdgspzcard_button-cancel":"取消","modalcontainer_4102_hqysdgspzcard_main-container":"","modalcontainer_4102_hqysdgspzcard_like-card-container":"","modalcontainer_4102_hqysdgspzcard_basic-form-component-ref":"","modalcontainer_4102_hqysdgspzcard_detail-container":"","modalcontainer_4102_hqysdgspzcard_detail-section":"","modalcontainer_4102_hqysdgspzcard_Section/detail-section/mainTitle":"","modalcontainer_4102_hqysdgspzcard_Section/detail-section/subTitle":"","modalcontainer_4102_hqysdgspzcard_detail-tab":"","modalcontainer_4102_hqysdgspzcard_hqysdgspzmx-tab-page":"实动工时配置明细","modalcontainer_4102_hqysdgspzcard_hqysdgspzmx-component-ref":"","modalcontainer_4102_hqysdgspzcard_hqysdgspzmx-tab-toolbar":"","modalcontainer_4102_hqysdgspzcard_hqysdgspzmxAddButton":"新增","modalcontainer_4102_hqysdgspzcard_hqysdgspzmxRemoveButton":"删除","modalcontainer_4102_hqysdgspzcard_basic-form-component":"","modalcontainer_4102_hqysdgspzcard_basic-form-section":"","modalcontainer_4102_hqysdgspzcard_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_4102_hqysdgspzcard_Section/basic-form-section/subTitle":"","modalcontainer_4102_hqysdgspzcard_basic-form-layout":"","modalcontainer_4102_hqysdgspzcard_processName_fb5bcb45_flcw":"工序名称","modalcontainer_4102_hqysdgspzcard_TextBox/processName_fb5bcb45_flcw/placeHolder":"","modalcontainer_4102_hqysdgspzcard_processCode_7b742922_smos":"工序编码","modalcontainer_4102_hqysdgspzcard_TextBox/processCode_7b742922_smos/placeHolder":"","modalcontainer_4102_hqysdgspzcard_workshop_Workshop_MomFactoryName_e04de722_tjto":"工厂名称","modalcontainer_4102_hqysdgspzcard_LookupEdit/workshop_Workshop_MomFactoryName_e04de722_tjto/placeHolder":"","modalcontainer_4102_hqysdgspzcard_LookupEdit/workshop_Workshop_MomFactoryName_e04de722_tjto/dialogTitle":"","modalcontainer_4102_hqysdgspzcard_type_a28670ca_reh5":"类型","modalcontainer_4102_hqysdgspzcard_EnumField/type_a28670ca_reh5/placeHolder":"","modalcontainer_4102_hqysdgspzcard_EnumField/type_a28670ca_reh5/enumData/0":"产能计算","modalcontainer_4102_hqysdgspzcard_EnumField/type_a28670ca_reh5/enumData/1":"工序对比","modalcontainer_4102_hqysdgspzcard_processGroup_78e43918_b1uj":"工序分组","modalcontainer_4102_hqysdgspzcard_TextBox/processGroup_78e43918_b1uj/placeHolder":"","modalcontainer_4102_hqysdgspzcard_workingDays_960294b3_zd28":"工作天数","modalcontainer_4102_hqysdgspzcard_NumberSpinner/workingDays_960294b3_zd28/placeHolder":"","modalcontainer_4102_hqysdgspzcard_numberOfWorkers_a3911ccb_be50":"作业人数","modalcontainer_4102_hqysdgspzcard_NumberSpinner/numberOfWorkers_a3911ccb_be50/placeHolder":"","modalcontainer_4102_hqysdgspzcard_dailyWorkingHours_6073720a_vm3r":"每日工时","modalcontainer_4102_hqysdgspzcard_NumberSpinner/dailyWorkingHours_6073720a_vm3r/placeHolder":"","modalcontainer_4102_hqysdgspzcard_coefficient1_5a243d2b_scrp":"系数1","modalcontainer_4102_hqysdgspzcard_TextBox/coefficient1_5a243d2b_scrp/placeHolder":"","modalcontainer_4102_hqysdgspzcard_coefficient2_e1feef42_ae4u":"系数2","modalcontainer_4102_hqysdgspzcard_TextBox/coefficient2_e1feef42_ae4u/placeHolder":"","modalcontainer_4102_hqysdgspzcard_coefficient3_da779760_fef1":"系数3","modalcontainer_4102_hqysdgspzcard_TextBox/coefficient3_da779760_fef1/placeHolder":"","modalcontainer_4102_hqysdgspzcard_hqysdgspzmx-component":"","modalcontainer_4102_hqysdgspzcard_hqysdgspzmx-component-layout":"","modalcontainer_4102_hqysdgspzcard_dataGrid_hqysdgspzmx":"","modalcontainer_4102_hqysdgspzcard_DataGrid/dataGrid_hqysdgspzmx/lineNumberTitle":"","modalcontainer_4102_hqysdgspzcard_DataGrid/dataGrid_hqysdgspzmx/OperateEditButton":"编辑","modalcontainer_4102_hqysdgspzcard_DataGrid/dataGrid_hqysdgspzmx/OperateDeleteButton":"删除","modalcontainer_4102_hqysdgspzcard_DataGrid/dataGrid_hqysdgspzmx/OperateColumn":"操作","modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessName_117412b1_vzbq":"工序名称","modalcontainer_4102_hqysdgspzcard_GridField/process_Process_MomProcessName_117412b1_vzbq/editor/process_Process_MomProcessName_117412b1_s7g6":"工序名称","modalcontainer_4102_hqysdgspzcard_GridField/process_Process_MomProcessName_117412b1_vzbq/editor/LookupEdit/process_Process_MomProcessName_117412b1_s7g6/placeHolder":"","modalcontainer_4102_hqysdgspzcard_GridField/process_Process_MomProcessName_117412b1_vzbq/editor/LookupEdit/process_Process_MomProcessName_117412b1_s7g6/dialogTitle":"","modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessCode_61dac117_go8m":"工序编码","modalcontainer_4102_hqysdgspzcard_GridField/process_Process_MomProcessCode_61dac117_go8m/editor/process_Process_MomProcessCode_61dac117_lvfq":"工序编码","modalcontainer_4102_hqysdgspzcard_GridField/process_Process_MomProcessCode_61dac117_go8m/editor/TextBox/process_Process_MomProcessCode_61dac117_lvfq/placeHolder":"","modalcontainer_4102_hqysdgspzcard_process_Process_MomProcessContent_9447948f_zekv":"工序内容","modalcontainer_4102_hqysdgspzcard_GridField/process_Process_MomProcessContent_9447948f_zekv/editor/process_Process_MomProcessContent_9447948f_jngh":"工序内容","modalcontainer_4102_hqysdgspzcard_GridField/process_Process_MomProcessContent_9447948f_zekv/editor/MultiTextBox/process_Process_MomProcessContent_9447948f_jngh/placeHolder":"","modalcontainer_4102_hqysdgspzcard_coefficient1_d7b975fc_aarz":"系数1","modalcontainer_4102_hqysdgspzcard_GridField/coefficient1_d7b975fc_aarz/editor/coefficient1_d7b975fc_7wrd":"系数1","modalcontainer_4102_hqysdgspzcard_GridField/coefficient1_d7b975fc_aarz/editor/TextBox/coefficient1_d7b975fc_7wrd/placeHolder":"","modalcontainer_4102_hqysdgspzcard_coefficient2_a7b26477_0c3t":"系数2","modalcontainer_4102_hqysdgspzcard_GridField/coefficient2_a7b26477_0c3t/editor/coefficient2_a7b26477_hf4h":"系数2","modalcontainer_4102_hqysdgspzcard_GridField/coefficient2_a7b26477_0c3t/editor/TextBox/coefficient2_a7b26477_hf4h/placeHolder":""}};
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
          const versionKey = "dgmomglhqysdgspz/" + langCode + ".json";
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
