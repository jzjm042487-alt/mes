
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/gcjmhqygzzxma/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","momRegion_269d66f6_pb9m":"所属区域","associatedArea_AssociatedArea_MomBaseName_4660eae0_ix4k":"基地名称","associatedCompany_AssociatedCompany_MomCompanyName_c5cb6f9b_wpdn":"公司名称","momAssociatedFactory_MomAssociatedFactory_MomFactoryName_eec7f97e_qqeo":"工厂名称","momAssociatedPlant_MomAssociatedPlant_MomPlantName_ed2d1058_zqzb":"厂区名称","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/1cfe71df-66ad-4b0f-9e67-2c1893cdc521":"主键","QueryScheme/query-scheme-1/1cfe71df-66ad-4b0f-9e67-2c1893cdc521/placeHolder":"","QueryScheme/query-scheme-1/cc65589b-1ef3-46f4-8cff-3e8d266de138":"版本","QueryScheme/query-scheme-1/cc65589b-1ef3-46f4-8cff-3e8d266de138/placeHolder":"","QueryScheme/query-scheme-1/000b4cbf-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/000b4cbf-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/000b4cbf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/000b4cbf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/000b4cbf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/000b4cbf-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/ef0a1458-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/ef0a1458-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/7379e736-e213-4093-a90d-e055b59e9981":"工作中心编码","QueryScheme/query-scheme-1/7379e736-e213-4093-a90d-e055b59e9981/placeHolder":"","QueryScheme/query-scheme-1/96aca762-3cc1-4096-bf07-81b52ea384a8":"工作中心名称","QueryScheme/query-scheme-1/96aca762-3cc1-4096-bf07-81b52ea384a8/placeHolder":"","QueryScheme/query-scheme-1/4089ab86-ce20-4be2-9fcc-c2ca7bb21079":"工作中心类型","QueryScheme/query-scheme-1/4089ab86-ce20-4be2-9fcc-c2ca7bb21079/placeHolder":"","QueryScheme/query-scheme-1/4089ab86-ce20-4be2-9fcc-c2ca7bb21079/control/enumValues/0":"机器人工作中心","QueryScheme/query-scheme-1/4089ab86-ce20-4be2-9fcc-c2ca7bb21079/control/enumValues/1":"人工工作中心","QueryScheme/query-scheme-1/a0c62bca-0578-4a87-81d2-1ce5404263d5":"备料中心","QueryScheme/query-scheme-1/a0c62bca-0578-4a87-81d2-1ce5404263d5/placeHolder":"","QueryScheme/query-scheme-1/a0c62bca-0578-4a87-81d2-1ce5404263d5/control/enumValues/0":"是","QueryScheme/query-scheme-1/a0c62bca-0578-4a87-81d2-1ce5404263d5/control/enumValues/1":"否","QueryScheme/query-scheme-1/269d66f6-5b34-4147-a31f-d328fe4d54e8":"所属区域","QueryScheme/query-scheme-1/269d66f6-5b34-4147-a31f-d328fe4d54e8/placeHolder":"","QueryScheme/query-scheme-1/269d66f6-5b34-4147-a31f-d328fe4d54e8/control/help/dialogTitle":"","QueryScheme/query-scheme-1/6dd1ed3d-994f-4360-a179-01c57bec1615":"数据类型(备用)","QueryScheme/query-scheme-1/6dd1ed3d-994f-4360-a179-01c57bec1615/placeHolder":"","QueryScheme/query-scheme-1/f4d9d3c8-02bb-4278-b428-f9e552533b76":"备注","QueryScheme/query-scheme-1/f4d9d3c8-02bb-4278-b428-f9e552533b76/placeHolder":"","QueryScheme/query-scheme-1/d735a298-64d5-4511-96ee-b14e3edf18fb":"备用字段1","QueryScheme/query-scheme-1/d735a298-64d5-4511-96ee-b14e3edf18fb/placeHolder":"","QueryScheme/query-scheme-1/9b2553d5-5d5d-4002-a3aa-58e5ff3bcb6c":"备用字段2","QueryScheme/query-scheme-1/9b2553d5-5d5d-4002-a3aa-58e5ff3bcb6c/placeHolder":"","QueryScheme/query-scheme-1/b2852df3-20c0-4d79-a8df-41531f2ffcf3":"备用字段3","QueryScheme/query-scheme-1/b2852df3-20c0-4d79-a8df-41531f2ffcf3/placeHolder":"","QueryScheme/query-scheme-1/8ff373fa-08a3-40be-83c6-c5499655d2b7":"备用字段4","QueryScheme/query-scheme-1/8ff373fa-08a3-40be-83c6-c5499655d2b7/placeHolder":"","QueryScheme/query-scheme-1/2cbb71ad-2a26-482f-83fa-04d7e40eaf7b":"备用字段5","QueryScheme/query-scheme-1/2cbb71ad-2a26-482f-83fa-04d7e40eaf7b/placeHolder":"","QueryScheme/query-scheme-1/d84982ee-0b08-49af-832c-d1baac9aeee6":"备用字段6","QueryScheme/query-scheme-1/d84982ee-0b08-49af-832c-d1baac9aeee6/placeHolder":"","QueryScheme/query-scheme-1/57c7b4f1-4417-4474-b571-3dea3be115ca":"备用字段7","QueryScheme/query-scheme-1/57c7b4f1-4417-4474-b571-3dea3be115ca/placeHolder":"","QueryScheme/query-scheme-1/c2898082-2d4a-43ee-a027-b42556b7c378":"备用字段8","QueryScheme/query-scheme-1/c2898082-2d4a-43ee-a027-b42556b7c378/placeHolder":"","QueryScheme/query-scheme-1/56a77b61-5717-4c35-b790-59b3c80df2ce":"备用字段9","QueryScheme/query-scheme-1/56a77b61-5717-4c35-b790-59b3c80df2ce/placeHolder":"","QueryScheme/query-scheme-1/d35b7cfe-4824-42c4-857a-1f811823b1cf":"备用字段10","QueryScheme/query-scheme-1/d35b7cfe-4824-42c4-857a-1f811823b1cf/placeHolder":"","QueryScheme/query-scheme-1/ac078f4f-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/ac078f4f-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/ac078f4f-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/ac078f4f-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/ac078f4f-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/ac078f4f-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/ac078f4f-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/ac078f4f-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/4b6a7cb0-abdf-4a6b-9688-e94e0a670fb3":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/4b6a7cb0-abdf-4a6b-9688-e94e0a670fb3/placeHolder":"","QueryScheme/query-scheme-1/fdf5fe8f-8841-480e-a769-366bad4d3548":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/fdf5fe8f-8841-480e-a769-366bad4d3548/placeHolder":"","QueryScheme/query-scheme-1/388a3f1e-b8fc-4f66-86f7-e516ea347b7d":"数据状态布尔类型","QueryScheme/query-scheme-1/388a3f1e-b8fc-4f66-86f7-e516ea347b7d/placeHolder":"","QueryScheme/query-scheme-1/388a3f1e-b8fc-4f66-86f7-e516ea347b7d/control/enumValues/true":"true","QueryScheme/query-scheme-1/388a3f1e-b8fc-4f66-86f7-e516ea347b7d/control/enumValues/false":"false","root-component":"","root-layout":"","query-scheme-container-42e0":"","Section/query-scheme-container-42e0/mainTitle":"","Section/query-scheme-container-42e0/subTitle":"","query-scheme-42e0":"默认筛选方案","QueryScheme/query-scheme-42e0/filterText":"筛选","QueryScheme/query-scheme-42e0/7379e736-e213-4093-a90d-e055b59e9981":"工作中心编码","QueryScheme/query-scheme-42e0/7379e736-e213-4093-a90d-e055b59e9981/placeHolder":"","QueryScheme/query-scheme-42e0/96aca762-3cc1-4096-bf07-81b52ea384a8":"工作中心名称","QueryScheme/query-scheme-42e0/96aca762-3cc1-4096-bf07-81b52ea384a8/placeHolder":"","QueryScheme/query-scheme-42e0/7d1e44e0-ae7c-4405-b622-c6c164850793":"所属区域名称","QueryScheme/query-scheme-42e0/7d1e44e0-ae7c-4405-b622-c6c164850793/placeHolder":"","QueryScheme/query-scheme-42e0/7d1e44e0-ae7c-4405-b622-c6c164850793/control/help/dialogTitle":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工作中心管理","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"删除","toolBarItem-zmo8":"删除","page-main":"","modalcontainer_6512":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/headerGroup/groupHeader_1694569683831":"工作中心2","DataGrid/dataGrid/headerGroup/groupHeader_1":"工作中心","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momWorkCenterCode_7379e736_d38o":"工作中心编码","momWorkCenterName_96aca762_0bl0":"工作中心名称","momWorkCenterType_4089ab86_lskf":"工作中心类型","GridField/momWorkCenterType_4089ab86_lskf/enumData/0":"机器人工作中心","GridField/momWorkCenterType_4089ab86_lskf/enumData/1":"人工工作中心","momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_7d1e44e0_k2s0":"所属区域","momMaterialPreparationCenter_a0c62bca_j1uh":"备料中心","GridField/momMaterialPreparationCenter_a0c62bca_j1uh/enumData/0":"是","GridField/momMaterialPreparationCenter_a0c62bca_j1uh/enumData/1":"否","momCreateEdit_CreatedBy_ac078f4f_67f5":"创建人","momCreateEdit_CreatedOn_ac078f4f_4vl5":"创建时间","momCreateEdit_LastChangedBy_ac078f4f_kx6c":"更新人","momCreateEdit_LastChangedOn_ac078f4f_4d9r":"最后修改时间","modalcontainer_6512_gcjmhqygzzxwhs_TextBox/momRegion_f4b0cf31_7ko4/placeHolder":"","modalcontainer_6512_gcjmhqygzzxwhs_momRegion_f4b0cf31_7ko4":"所属区域","modalcontainer_6512_gcjmhqygzzxwhs_LookupEdit/momRegion_f4b0cf31_7ko4/placeHolder":"","modalcontainer_6512_gcjmhqygzzxwhs_LookupEdit/momRegion_f4b0cf31_7ko4/dialogTitle":"","modalcontainer_6512_gcjmhqygzzxwhs_root-component":"","modalcontainer_6512_gcjmhqygzzxwhs_root-layout":"","modalcontainer_6512_gcjmhqygzzxwhs_page-layout":"","modalcontainer_6512_gcjmhqygzzxwhs_page-container":"","modalcontainer_6512_gcjmhqygzzxwhs_page-header":"","modalcontainer_6512_gcjmhqygzzxwhs_header-nav":"","modalcontainer_6512_gcjmhqygzzxwhs_header-title-container":"","modalcontainer_6512_gcjmhqygzzxwhs_page-header-title":"","modalcontainer_6512_gcjmhqygzzxwhs_title":"工作中心维护","modalcontainer_6512_gcjmhqygzzxwhs_page-header-toolbar":"","modalcontainer_6512_gcjmhqygzzxwhs_button-add":"新增","modalcontainer_6512_gcjmhqygzzxwhs_button-edit":"编辑","modalcontainer_6512_gcjmhqygzzxwhs_basic-form-component-ref":"","modalcontainer_6512_gcjmhqygzzxwhs_footer-buttons":"","modalcontainer_6512_gcjmhqygzzxwhs_button-save":"保存","modalcontainer_6512_gcjmhqygzzxwhs_button-cancel":"取消","modalcontainer_6512_gcjmhqygzzxwhs_basic-form-component":"","modalcontainer_6512_gcjmhqygzzxwhs_basic-form-section":"","modalcontainer_6512_gcjmhqygzzxwhs_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_6512_gcjmhqygzzxwhs_Section/basic-form-section/subTitle":"","modalcontainer_6512_gcjmhqygzzxwhs_basic-form-layout":"","modalcontainer_6512_gcjmhqygzzxwhs_momWorkCenterCode_f19a80cd_qamy":"工作中心编码","modalcontainer_6512_gcjmhqygzzxwhs_TextBox/momWorkCenterCode_f19a80cd_qamy/placeHolder":"","modalcontainer_6512_gcjmhqygzzxwhs_momWorkCenterName_7c3132bd_fh6z":"工作中心名称","modalcontainer_6512_gcjmhqygzzxwhs_TextBox/momWorkCenterName_7c3132bd_fh6z/placeHolder":"","modalcontainer_6512_gcjmhqygzzxwhs_momWorkCenterType_acf15b79_fybo":"工作中心类型","modalcontainer_6512_gcjmhqygzzxwhs_EnumField/momWorkCenterType_acf15b79_fybo/placeHolder":"","modalcontainer_6512_gcjmhqygzzxwhs_EnumField/momWorkCenterType_acf15b79_fybo/enumData/0":"机器人工作中心","modalcontainer_6512_gcjmhqygzzxwhs_EnumField/momWorkCenterType_acf15b79_fybo/enumData/1":"人工工作中心","modalcontainer_6512_gcjmhqygzzxwhs_momMaterialPreparationCenter_dcf8fad6_kne7":"备料中心","modalcontainer_6512_gcjmhqygzzxwhs_RadioGroup/momMaterialPreparationCenter_dcf8fad6_kne7/0":"是","modalcontainer_6512_gcjmhqygzzxwhs_RadioGroup/momMaterialPreparationCenter_dcf8fad6_kne7/1":"否","modalcontainer_6512_gcjmhqygzzxwhs_momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7":"所属区域","modalcontainer_6512_gcjmhqygzzxwhs_LookupEdit/momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7/placeHolder":"","modalcontainer_6512_gcjmhqygzzxwhs_LookupEdit/momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_99ca0e82_qqs7/dialogTitle":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gcjmhqygzzxma/" + langCode + ".json";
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
