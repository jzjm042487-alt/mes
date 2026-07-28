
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/dgyjylinemanagementfromz/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","toolBarItem-abgm":"按钮","momFeature_37b1c26d_ite2":"产线特征信息","GridField/momFeature_37b1c26d_ite2/enumData/0":"没有特殊处理","GridField/momFeature_37b1c26d_ite2/enumData/1":"代表在0.5-1M 时先切第一段","GridField/momFeature_37b1c26d_ite2/enumData/2":"代表切完后再完全其他工序","momIsSawing_8f4fd444_183p":"可同时锯切两根","GridField/momIsSawing_8f4fd444_183p/enumData/0":"是","GridField/momIsSawing_8f4fd444_183p/enumData/1":"否","momSawingOnelength_bf5fd788_8m6m":"是否锯切第一段可允许长度在0.5-1m","GridField/momSawingOnelength_bf5fd788_8m6m/enumData/0":"是","GridField/momSawingOnelength_bf5fd788_8m6m/enumData/1":"否","momProductionlinebpan_524b22be_0p26":"产线所属跨","GridField/momProductionlinebpan_524b22be_0p26/enumData/0":"5跨","GridField/momProductionlinebpan_524b22be_0p26/enumData/1":"7跨","momXBK_MomXBK_MomReservoirAreaName_bdc313c5_2quu":"线边库","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/801efc5c-7cef-47ff-ac05-67dba79c6df4":"主键","QueryScheme/query-scheme-1/801efc5c-7cef-47ff-ac05-67dba79c6df4/placeHolder":"","QueryScheme/query-scheme-1/13658bcf-08cf-4deb-ad4a-f22813dc91e7":"版本","QueryScheme/query-scheme-1/13658bcf-08cf-4deb-ad4a-f22813dc91e7/placeHolder":"","QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35":"产线编码","QueryScheme/query-scheme-1/f29e48f8-95ee-4d68-baee-a7f99be22c35/placeHolder":"","QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25":"产线名称","QueryScheme/query-scheme-1/9f47adb9-f54c-4236-9e58-074d04073e25/placeHolder":"","QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415":"生产类型","QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/placeHolder":"","QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/0":"连续生产","QueryScheme/query-scheme-1/ef01a8c8-08a5-49a3-a4c6-1a210f0f0415/control/enumValues/1":"不连续生产","QueryScheme/query-scheme-1/30b90229-55f0-4fd1-9658-e2011cdea52f":"工作中心","QueryScheme/query-scheme-1/30b90229-55f0-4fd1-9658-e2011cdea52f/placeHolder":"","QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b":"工作中心名称","QueryScheme/query-scheme-1/c7d95c21-e38f-4b2c-ad43-ca08e837a12b/placeHolder":"","QueryScheme/query-scheme-1/2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea":"备用字段1","QueryScheme/query-scheme-1/2bb3ecb9-2859-4de2-9c8d-1f7775fa00ea/placeHolder":"","QueryScheme/query-scheme-1/bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9":"备用字段2","QueryScheme/query-scheme-1/bae0c9ca-4acf-4cde-83d5-f5f2f8240fe9/placeHolder":"","QueryScheme/query-scheme-1/77ada469-79ad-4275-9ecf-7c7a6d2cfbcc":"备用字段3","QueryScheme/query-scheme-1/77ada469-79ad-4275-9ecf-7c7a6d2cfbcc/placeHolder":"","QueryScheme/query-scheme-1/a5462137-187a-4c7d-a1fd-699963e5bfbb":"备用字段4","QueryScheme/query-scheme-1/a5462137-187a-4c7d-a1fd-699963e5bfbb/placeHolder":"","QueryScheme/query-scheme-1/771445d5-1cea-4d81-99a0-7fed554ff00a":"备用字段5","QueryScheme/query-scheme-1/771445d5-1cea-4d81-99a0-7fed554ff00a/placeHolder":"","QueryScheme/query-scheme-1/4e16e41d-d302-4958-945d-6d8ab35293c3":"备用字段6","QueryScheme/query-scheme-1/4e16e41d-d302-4958-945d-6d8ab35293c3/placeHolder":"","QueryScheme/query-scheme-1/06536e8d-5067-4fb5-b028-af58332a1dc6":"备用字段7","QueryScheme/query-scheme-1/06536e8d-5067-4fb5-b028-af58332a1dc6/placeHolder":"","QueryScheme/query-scheme-1/1e7a2b14-593f-441e-9daa-11982081dbe6":"备用字段8","QueryScheme/query-scheme-1/1e7a2b14-593f-441e-9daa-11982081dbe6/placeHolder":"","QueryScheme/query-scheme-1/7d0d4c9b-7469-44b4-89ad-34ac39187f03":"备用字段9","QueryScheme/query-scheme-1/7d0d4c9b-7469-44b4-89ad-34ac39187f03/placeHolder":"","QueryScheme/query-scheme-1/617061d0-dbbb-4641-927f-177c0b3f1fea":"备用字段10","QueryScheme/query-scheme-1/617061d0-dbbb-4641-927f-177c0b3f1fea/placeHolder":"","QueryScheme/query-scheme-1/0409b66a-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/0409b66a-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/0409b66a-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/0409b66a-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/0409b66a-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/0409b66a-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/0409b66a-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/0409b66a-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/placeHolder":"","QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/control/enumValues/true":"true","QueryScheme/query-scheme-1/c5e2f3de-bb6a-4ca7-96e2-e4f9fb5e81a1/control/enumValues/false":"false","QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622":"车间编码","QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/placeHolder":"","QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/0":"A102","QueryScheme/query-scheme-1/ddb0a2bf-6e10-40dd-8a08-019f6d691622/control/enumValues/1":"A102_2","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"产线管理页面","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"批量删除","page-main":"","data-grid-component-ref":"","modalcontainer_7687":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineCode_f29e48f8_ekcs":"产线编码","momLineName_9f47adb9_97jc":"产线名称","momStore_MomStore_MomReservoirAreaName_23668c84_1630":"库区名称","momWorkCenterName_MomWorkCenterName_MomWorkCenterName_c7d95c21_031m":"工作中心名称","momProductionType_ef01a8c8_rjlm":"生产类型","GridField/momProductionType_ef01a8c8_rjlm/enumData/0":"连续生产","GridField/momProductionType_ef01a8c8_rjlm/enumData/1":"不连续生产","momLineMethod_59b60582_svhg":"产线方式","GridField/momLineMethod_59b60582_svhg/enumData/0":"手动","GridField/momLineMethod_59b60582_svhg/enumData/1":"自动","momLineState_ff0258a7_8hy0":"产线状态","GridField/momLineState_ff0258a7_8hy0/enumData/1":"运行中","GridField/momLineState_ff0258a7_8hy0/enumData/2":"已暂停","momLineType_17ba2809_7puc":"产线类型","GridField/momLineType_17ba2809_7puc/enumData/1":"备料设备","GridField/momLineType_17ba2809_7puc/enumData/2":"对接焊设备","GridField/momLineType_17ba2809_7puc/enumData/3":"弯管设备","GridField/momLineType_17ba2809_7puc/enumData/4":"装配设备","workshopCode_ddb0a2bf_ovnj":"车间编码","GridField/workshopCode_ddb0a2bf_ovnj/enumData/0":"A102","GridField/workshopCode_ddb0a2bf_ovnj/enumData/1":"A102_2","momCreateEdit_CreatedBy_0409b66a_2fb7":"创建人","momCreateEdit_CreatedOn_0409b66a_tx89":"创建时间","momCreateEdit_LastChangedBy_0409b66a_5uen":"最后修改人","momCreateEdit_LastChangedOn_0409b66a_ct0j":"最后修改时间","modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_button-add":"新增","modalcontainer_7687_dgyjylinemanagementfromt_button-edit":"编辑","modalcontainer_7687_dgyjylinemanagementfromt_momBy1_7b95f886_f4x2":"备用字段1","modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momBy1_7b95f886_f4x2/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_momBy1_7b95f886_uj9z":"备用字段1","modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momBy1_7b95f886_uj9z/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_momBy2_016f022e_gsh7":"备用字段2","modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momBy2_016f022e_gsh7/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6":"线边库","modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momXBK_MomXBK_MomReservoirAreaName_6284d758_jzf6/dialogTitle":"","modalcontainer_7687_dgyjylinemanagementfromt_root-component":"","modalcontainer_7687_dgyjylinemanagementfromt_root-layout":"","modalcontainer_7687_dgyjylinemanagementfromt_page-header":"","modalcontainer_7687_dgyjylinemanagementfromt_header-nav":"","modalcontainer_7687_dgyjylinemanagementfromt_header-title-container":"","modalcontainer_7687_dgyjylinemanagementfromt_page-header-title":"","modalcontainer_7687_dgyjylinemanagementfromt_title":"产线管理维护","modalcontainer_7687_dgyjylinemanagementfromt_page-header-toolbar":"","modalcontainer_7687_dgyjylinemanagementfromt_button-save":"保存","modalcontainer_7687_dgyjylinemanagementfromt_button-cancel":"取消","modalcontainer_7687_dgyjylinemanagementfromt_main-container":"","modalcontainer_7687_dgyjylinemanagementfromt_like-card-container":"","modalcontainer_7687_dgyjylinemanagementfromt_basic-form-component-ref":"","modalcontainer_7687_dgyjylinemanagementfromt_basic-form-component":"","modalcontainer_7687_dgyjylinemanagementfromt_basic-form-section":"","modalcontainer_7687_dgyjylinemanagementfromt_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_7687_dgyjylinemanagementfromt_Section/basic-form-section/subTitle":"","modalcontainer_7687_dgyjylinemanagementfromt_basic-form-layout":"","modalcontainer_7687_dgyjylinemanagementfromt_momLineCode_6bd0d227_ihes":"产线编码","modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineCode_6bd0d227_ihes/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_momLineName_51b34e7a_2afc":"产线名称","modalcontainer_7687_dgyjylinemanagementfromt_TextBox/momLineName_51b34e7a_2afc/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m":"工作中心名称","modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momWorkCenterName_MomWorkCenterName_MomWorkCenterName_41758bd7_468m/dialogTitle":"","modalcontainer_7687_dgyjylinemanagementfromt_momProductionType_ac9bd51a_wah9":"生产类型","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/enumData/0":"连续生产","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionType_ac9bd51a_wah9/enumData/1":"不连续生产","modalcontainer_7687_dgyjylinemanagementfromt_momLineMethod_8a1b0be4_srxe":"产线方式","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/enumData/0":"手动","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineMethod_8a1b0be4_srxe/enumData/1":"自动","modalcontainer_7687_dgyjylinemanagementfromt_momLineType_da218704_bniv":"产线类型","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/1":"备料设备","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/2":"对接焊设备","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/3":"弯管设备","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momLineType_da218704_bniv/enumData/4":"装配设备","modalcontainer_7687_dgyjylinemanagementfromt_momFeature_7d19d85e_0ib6":"产线特征信息","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/0":"没有特殊处理","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/1":"代表在0.5-1M 时先切第一段","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momFeature_7d19d85e_0ib6/enumData/2":"代表切完后再完全其他工序","modalcontainer_7687_dgyjylinemanagementfromt_momProductionlinebpan_cb09f20b_kvbp":"产线所属跨","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/0":"5跨","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momProductionlinebpan_cb09f20b_kvbp/enumData/1":"7跨","modalcontainer_7687_dgyjylinemanagementfromt_momIsSawing_20fd8fc7_uq8k":"可同时锯切两根","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/enumData/0":"是","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momIsSawing_20fd8fc7_uq8k/enumData/1":"否","modalcontainer_7687_dgyjylinemanagementfromt_momSawingOnelength_0d4d880b_lg0c":"是否锯切第一段可允许长度在0.5-1m","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/0":"是","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/momSawingOnelength_0d4d880b_lg0c/enumData/1":"否","modalcontainer_7687_dgyjylinemanagementfromt_momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph":"库区名称","modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_LookupEdit/momStore_MomStore_MomReservoirAreaName_8f1fd10a_h4ph/dialogTitle":"","modalcontainer_7687_dgyjylinemanagementfromt_workshopCode_d271f54f_x8a2":"车间编码","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/placeHolder":"","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/enumData/0":"A102","modalcontainer_7687_dgyjylinemanagementfromt_EnumField/workshopCode_d271f54f_x8a2/enumData/1":"A102_2"}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgcxgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgyjylinemanagementfromz/" + langCode + ".json";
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
