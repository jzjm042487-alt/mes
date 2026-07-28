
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/dgmomglhqysymbzglform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","momUserCode_be121260_cr5m":"用户编码","momUserName_a6ee59fe_m4ji":"用户名称","momPostName_8164136d_sv1s":"岗位名称","momEmployeeID_MomEmployeeID_OrgIdPath_94715992_kcw8":"隶属单位","toolBarItem-9kf4":"取消关联","momAffFactory_2ffc1fe5_8qro":"所属工厂","momAffFactory_MomAffFactory_MomFactoryName_84bf9a9d_rf0n":"所属工厂","momAffWorkCenter_e88d7e9d_vv69":"工作中心","momAffFactory_2ffc1fe5_auiw":"所属工厂","momProductionLine_MomProductionLine_MomLineName_ecf7f37c_mf3v":"产线名称","toolBarItem-wmxn":"取消关联","toolBarItem-6ox8":"删除关联用户","toolBarItem-se2c":"删除子表数据","toolBarItem-6uqv":"删除关联用户","toolBarItem-dz3m":"删除关联用户","toolBarItem-ggqs":"删除子表关联用户","toolBarItem-8ph6":"删除子表数据","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"班组管理","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"删除","toolBarItem-utx6":"关联用户","toolBarItem-4mrv":"删除关联用户","toolBarItem-8w87":"按钮","main-container":"","content-splitter":"","content-list":"","left-data-grid-component-ref":"","content-main":"","modalcontainer_1443":"","header_6115":"","Header/header_6115/mainTitle":"关联用户","Header/header_6115/subTitle":"","right-data-grid-component-ref":"","modalcontainer_5343":"","left-data-grid-component":"","left-data-grid-section":"","Section/left-data-grid-section/mainTitle":"","Section/left-data-grid-section/subTitle":"","list-filter-container-rycj":"","list-filter-rycj":"","ListFilter/list-filter-rycj/18bc1ce2-e376-40d8-bbef-56d0156cfb67":"班组编码","ListFilter/list-filter-rycj/18bc1ce2-e376-40d8-bbef-56d0156cfb67/placeHolder":"","ListFilter/list-filter-rycj/53dabe49-a6f9-4798-ae4c-639b8ca3082f":"班组名称","ListFilter/list-filter-rycj/53dabe49-a6f9-4798-ae4c-639b8ca3082f/placeHolder":"","ListFilter/list-filter-rycj/e88d7e9d-6a29-4ae7-a3e0-b121bf8a23f4":"工作中心","ListFilter/list-filter-rycj/e88d7e9d-6a29-4ae7-a3e0-b121bf8a23f4/placeHolder":"","ListFilter/list-filter-rycj/clearSelectedText":"清空筛选","left-data-grid":"","DataGrid/left-data-grid/lineNumberTitle":"","DataGrid/left-data-grid/OperateEditButton":"编辑","DataGrid/left-data-grid/OperateDeleteButton":"删除","DataGrid/left-data-grid/OperateColumn":"操作","momTeamCode_18bc1ce2_lqh5":"班组编码","momTeamName_53dabe49_36s3":"班组名称","momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_49b3c960_bsss":"所属工厂","momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_b6c4227c_ixzn":"所属工作中心","momProductionLine_MomProductionLine_MomLineName_6cd81abf_8i7n":"产线名称","momCreateEdit_CreatedBy_7f756355_ygj5":"创建人","momCreateEdit_CreatedOn_7f756355_a2u1":"创建时间","momCreateEdit_LastChangedBy_7f756355_hgzo":"最后修改人","momCreateEdit_LastChangedOn_7f756355_fyt8":"最后修改时间","right-data-grid-component":"","right-data-grid-section":"","Section/right-data-grid-section/mainTitle":"","Section/right-data-grid-section/subTitle":"","right-data-grid":"","DataGrid/right-data-grid/lineNumberTitle":"","DataGrid/right-data-grid/OperateEditButton":"编辑","DataGrid/right-data-grid/OperateDeleteButton":"删除","DataGrid/right-data-grid/OperateColumn":"操作","momEmployeeID_MomEmployeeID_Name_195bb48a_w7ew":"用户名称","momEmployeeID_MomEmployeeID_Code_9504f2f6_1x7l":"用户编号","momPostName_8164136d_8klv":"岗位名称","modalcontainer_1443_dgmomglsymbzglwhform_TextBox/momAffWorkCenter_e960214e_0ix6/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_momAffFactory_3a530861_ohs1":"所属工厂","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAffFactory_3a530861_ohs1/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAffFactory_3a530861_ohs1/dialogTitle":"","modalcontainer_1443_dgmomglsymbzglwhform_momAffFactory_MomAffFactory_MomFactoryName_df719fa7_5mi3":"所属工厂","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAffFactory_MomAffFactory_MomFactoryName_df719fa7_5mi3/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAffFactory_MomAffFactory_MomFactoryName_df719fa7_5mi3/dialogTitle":"","modalcontainer_1443_dgmomglsymbzglwhform_momAffFactory_3a530861_o8r1":"所属工厂","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAffFactory_3a530861_o8r1/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAffFactory_3a530861_o8r1/dialogTitle":"","modalcontainer_1443_dgmomglsymbzglwhform_momAffWorkCenter_e960214e_0ix6":"所属工作中心","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAffWorkCenter_e960214e_0ix6/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAffWorkCenter_e960214e_0ix6/dialogTitle":"","modalcontainer_1443_dgmomglsymbzglwhform_TextBox/momProductionLine_MomProductionLine_MomLineName_f9cbe135_yxgj/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_momProductionLine_MomProductionLine_MomLineName_f9cbe135_yxgj":"产线名称","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momProductionLine_MomProductionLine_MomLineName_f9cbe135_yxgj/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momProductionLine_MomProductionLine_MomLineName_f9cbe135_yxgj/dialogTitle":"","modalcontainer_1443_dgmomglsymbzglwhform_TextBox/momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_root-component":"","modalcontainer_1443_dgmomglsymbzglwhform_root-layout":"","modalcontainer_1443_dgmomglsymbzglwhform_page-layout":"","modalcontainer_1443_dgmomglsymbzglwhform_page-container":"","modalcontainer_1443_dgmomglsymbzglwhform_page-header":"","modalcontainer_1443_dgmomglsymbzglwhform_header-nav":"","modalcontainer_1443_dgmomglsymbzglwhform_header-title-container":"","modalcontainer_1443_dgmomglsymbzglwhform_page-header-title":"","modalcontainer_1443_dgmomglsymbzglwhform_title":"班组管理维护表单","modalcontainer_1443_dgmomglsymbzglwhform_page-header-toolbar":"","modalcontainer_1443_dgmomglsymbzglwhform_button-add":"新增","modalcontainer_1443_dgmomglsymbzglwhform_button-edit":"编辑","modalcontainer_1443_dgmomglsymbzglwhform_basic-form-component-ref":"","modalcontainer_1443_dgmomglsymbzglwhform_footer-buttons":"","modalcontainer_1443_dgmomglsymbzglwhform_button-save":"保存","modalcontainer_1443_dgmomglsymbzglwhform_button-cancel":"取消","modalcontainer_1443_dgmomglsymbzglwhform_basic-form-component":"","modalcontainer_1443_dgmomglsymbzglwhform_basic-form-section":"","modalcontainer_1443_dgmomglsymbzglwhform_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_1443_dgmomglsymbzglwhform_Section/basic-form-section/subTitle":"","modalcontainer_1443_dgmomglsymbzglwhform_basic-form-layout":"","modalcontainer_1443_dgmomglsymbzglwhform_momTeamCode_85d0ccf4_aqf2":"班组编码","modalcontainer_1443_dgmomglsymbzglwhform_TextBox/momTeamCode_85d0ccf4_aqf2/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_momTeamName_480aa200_a2jj":"班组名称","modalcontainer_1443_dgmomglsymbzglwhform_TextBox/momTeamName_480aa200_a2jj/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr":"工厂名称","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr/dialogTitle":"","modalcontainer_1443_dgmomglsymbzglwhform_momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu":"工作中心名称","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu/dialogTitle":"","modalcontainer_1443_dgmomglsymbzglwhform_momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv":"产线名称","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_LookupEdit/momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv/dialogTitle":"","modalcontainer_1443_dgmomglsymbzglwhform_workshopCode_fd62e8f9_1ulq":"车间编码","modalcontainer_1443_dgmomglsymbzglwhform_EnumField/workshopCode_fd62e8f9_1ulq/placeHolder":"","modalcontainer_1443_dgmomglsymbzglwhform_EnumField/workshopCode_fd62e8f9_1ulq/enumData/0":"A102","modalcontainer_1443_dgmomglsymbzglwhform_EnumField/workshopCode_fd62e8f9_1ulq/enumData/1":"A102_2","modalcontainer_5343_dgmomglsymbzglglyhform_toolBarItem-intg":"测试","modalcontainer_5343_dgmomglsymbzglglyhform_toolBarItem-uuiy":"按钮","modalcontainer_5343_dgmomglsymbzglglyhform_toolBarItem-yk07":"下一页","modalcontainer_5343_dgmomglsymbzglglyhform_header_7845":"","modalcontainer_5343_dgmomglsymbzglglyhform_Header/header_7845/mainTitle":"标题","modalcontainer_5343_dgmomglsymbzglglyhform_Header/header_7845/subTitle":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-4lp6-component-ref":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-4lp6-component":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-4lp6-form-section":"","modalcontainer_5343_dgmomglsymbzglglyhform_Section/gspuserwithorgname-4lp6-form-section/mainTitle":"页面","modalcontainer_5343_dgmomglsymbzglglyhform_Section/gspuserwithorgname-4lp6-form-section/subTitle":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-4lp6-form-layout":"","modalcontainer_5343_dgmomglsymbzglglyhform_name_8802e453_veby":"页码","modalcontainer_5343_dgmomglsymbzglglyhform_TextBox/name_8802e453_veby/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_htmltemplate_6041":"","modalcontainer_5343_dgmomglsymbzglglyhform_TextBox/sysorgid_5afca21a_43xw/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_NumericBox/sysorgid_5afca21a_43xw/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_sysorgid_sysorgid_code_c6b7dd70_lzrr":"当前页","modalcontainer_5343_dgmomglsymbzglglyhform_TextBox/sysorgid_sysorgid_code_c6b7dd70_lzrr/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_sysorgid_sysorgid_name_578458e1_g9ye":"跳转页","modalcontainer_5343_dgmomglsymbzglglyhform_TextBox/sysorgid_sysorgid_name_578458e1_g9ye/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_sysorgid_5afca21a_43xw":"切换页","modalcontainer_5343_dgmomglsymbzglglyhform_NumberSpinner/sysorgid_5afca21a_43xw/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_topageindex_a004a865_h9mh":"跳转指定页","modalcontainer_5343_dgmomglsymbzglglyhform_TextBox/topageindex_a004a865_h9mh/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_turnpageindex_4d3b990c_0r9c":"翻页","modalcontainer_5343_dgmomglsymbzglglyhform_NumberSpinner/turnpageindex_4d3b990c_0r9c/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-memq-component-ref":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-memq-component":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-memq-form-section":"","modalcontainer_5343_dgmomglsymbzglglyhform_Section/gspuserwithorgname-memq-form-section/mainTitle":"系统用户","modalcontainer_5343_dgmomglsymbzglglyhform_Section/gspuserwithorgname-memq-form-section/subTitle":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-memq-form-layout":"","modalcontainer_5343_dgmomglsymbzglglyhform_pagenowindex_f89d32d7_r08n":"当前页","modalcontainer_5343_dgmomglsymbzglglyhform_TextBox/pagenowindex_f89d32d7_r08n/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_pagenowindex_f89d32d7_adiq":"当前页","modalcontainer_5343_dgmomglsymbzglglyhform_TextBox/pagenowindex_f89d32d7_adiq/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-74np-component-ref":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-74np-component":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-74np-form-section":"","modalcontainer_5343_dgmomglsymbzglglyhform_Section/gspuserwithorgname-74np-form-section/mainTitle":"系统用户","modalcontainer_5343_dgmomglsymbzglglyhform_Section/gspuserwithorgname-74np-form-section/subTitle":"","modalcontainer_5343_dgmomglsymbzglglyhform_gspuserwithorgname-74np-form-layout":"","modalcontainer_5343_dgmomglsymbzglglyhform_pagenowindex_f89d32d7_vuez":"当前页","modalcontainer_5343_dgmomglsymbzglglyhform_TextBox/pagenowindex_f89d32d7_vuez/placeHolder":"","modalcontainer_5343_dgmomglsymbzglglyhform_htmltemplate_3192":"","modalcontainer_5343_dgmomglsymbzglglyhform_toolBarItem-z96e":"按钮","modalcontainer_5343_dgmomglsymbzglglyhform_toolBarItem-1qxp":"按钮","modalcontainer_5343_dgmomglsymbzglglyhform_toolBarItem-mzca":"上一页","modalcontainer_5343_dgmomglsymbzglglyhform_toolBarItem-33i5":"下一页","modalcontainer_5343_dgmomglsymbzglglyhform_toolBarItem-iyyc":"按钮","modalcontainer_5343_dgmomglsymbzglglyhform_root-component":"","modalcontainer_5343_dgmomglsymbzglglyhform_root-layout":"","modalcontainer_5343_dgmomglsymbzglglyhform_main-container":"","modalcontainer_5343_dgmomglsymbzglglyhform_multi-select-component-ref":"","modalcontainer_5343_dgmomglsymbzglglyhform_multi-select-component":"","modalcontainer_5343_dgmomglsymbzglglyhform_multi-select-layout":"","modalcontainer_5343_dgmomglsymbzglglyhform_multiSelect":"","modalcontainer_5343_dgmomglsymbzglglyhform_multi-select-toolbar-out":"","modalcontainer_5343_dgmomglsymbzglglyhform_multi-select-toolbar":"","modalcontainer_5343_dgmomglsymbzglglyhform_page-header-toolbar":"","modalcontainer_5343_dgmomglsymbzglglyhform_button-save":"保存","modalcontainer_5343_dgmomglsymbzglglyhform_button-cancel":"取消"}};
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
          const versionKey = "dgmomglhqysymbzglform/" + langCode + ".json";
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
