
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/gcjmsymqyglform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momPlantArea_fcbd0012_mhgz":"所属厂区","momAssociatedFactory_MomAssociatedFactory_MomFactoryName_c2fe62f4_aijf":"工厂名称","associatedArea_AssociatedArea_MomBaseName_c47b290f_g0m9":"基地名称","associatedCompany_AssociatedCompany_MomCompanyName_4e9b5f00_h22f":"公司名称","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/8a7fd177-fb80-424f-9784-7eb6f331f637":"主键","QueryScheme/query-scheme-1/8a7fd177-fb80-424f-9784-7eb6f331f637/placeHolder":"","QueryScheme/query-scheme-1/87e6fcb0-1428-4189-b665-35b63aac581c":"版本","QueryScheme/query-scheme-1/87e6fcb0-1428-4189-b665-35b63aac581c/placeHolder":"","QueryScheme/query-scheme-1/b5760e42-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/b5760e42-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/b5760e42-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/b5760e42-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/b5760e42-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/b5760e42-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/29e84b99-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/29e84b99-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/fdc94960-7b76-4afa-9782-01f5339e3ab0":"区域编码","QueryScheme/query-scheme-1/fdc94960-7b76-4afa-9782-01f5339e3ab0/placeHolder":"","QueryScheme/query-scheme-1/5cfce48d-cccf-43a6-be5c-d8a612bf517a":"区域名称","QueryScheme/query-scheme-1/5cfce48d-cccf-43a6-be5c-d8a612bf517a/placeHolder":"","QueryScheme/query-scheme-1/db1c550e-d0b0-484d-be5f-f09480c5b02c":"负责人","QueryScheme/query-scheme-1/db1c550e-d0b0-484d-be5f-f09480c5b02c/placeHolder":"","QueryScheme/query-scheme-1/fcbd0012-04ce-4aa3-8751-4be391adcba8":"所属厂区","QueryScheme/query-scheme-1/fcbd0012-04ce-4aa3-8751-4be391adcba8/placeHolder":"","QueryScheme/query-scheme-1/fcbd0012-04ce-4aa3-8751-4be391adcba8/control/help/dialogTitle":"","QueryScheme/query-scheme-1/44d6f689-0a5c-44bb-b6b1-e324ca2d5b15":"数据类型（备用）","QueryScheme/query-scheme-1/44d6f689-0a5c-44bb-b6b1-e324ca2d5b15/placeHolder":"","QueryScheme/query-scheme-1/a0d29809-fc88-49c7-b79f-3c224fd9bfaf":"备注","QueryScheme/query-scheme-1/a0d29809-fc88-49c7-b79f-3c224fd9bfaf/placeHolder":"","QueryScheme/query-scheme-1/f513a763-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/f513a763-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/f513a763-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/f513a763-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/f513a763-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/f513a763-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/f513a763-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/f513a763-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/3c0feeb0-51a0-4017-a209-5baf2620eb64":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/3c0feeb0-51a0-4017-a209-5baf2620eb64/placeHolder":"","QueryScheme/query-scheme-1/2936c0ef-cf66-4457-a85f-0cb5ca4d78dc":"备用字段1","QueryScheme/query-scheme-1/2936c0ef-cf66-4457-a85f-0cb5ca4d78dc/placeHolder":"","QueryScheme/query-scheme-1/1452c339-6271-4923-8239-a20497309e18":"备用字段2","QueryScheme/query-scheme-1/1452c339-6271-4923-8239-a20497309e18/placeHolder":"","QueryScheme/query-scheme-1/c90f0656-ec62-45c1-acc6-cdd0ea99c7d6":"备用字段3","QueryScheme/query-scheme-1/c90f0656-ec62-45c1-acc6-cdd0ea99c7d6/placeHolder":"","QueryScheme/query-scheme-1/23962a99-50a3-4471-a461-148e5af4cfeb":"备用字段4","QueryScheme/query-scheme-1/23962a99-50a3-4471-a461-148e5af4cfeb/placeHolder":"","QueryScheme/query-scheme-1/3b53ed58-5e81-4b0c-8859-b6d62bd9b36f":"备用字段5","QueryScheme/query-scheme-1/3b53ed58-5e81-4b0c-8859-b6d62bd9b36f/placeHolder":"","QueryScheme/query-scheme-1/7d500069-91a5-4b98-9e26-6cbdfd88d42c":"备用字段6","QueryScheme/query-scheme-1/7d500069-91a5-4b98-9e26-6cbdfd88d42c/placeHolder":"","QueryScheme/query-scheme-1/19a2b87f-9d4c-4551-9dec-34ab9d0c7ea9":"备用字段7","QueryScheme/query-scheme-1/19a2b87f-9d4c-4551-9dec-34ab9d0c7ea9/placeHolder":"","QueryScheme/query-scheme-1/ca8dae41-84c9-4018-9790-e45a729a356d":"备用字段8","QueryScheme/query-scheme-1/ca8dae41-84c9-4018-9790-e45a729a356d/placeHolder":"","QueryScheme/query-scheme-1/00fa7079-08c2-4a47-86cf-5ab92a6b6439":"备用字段9","QueryScheme/query-scheme-1/00fa7079-08c2-4a47-86cf-5ab92a6b6439/placeHolder":"","QueryScheme/query-scheme-1/2315dace-b947-48a7-9f4d-55b9969212d6":"备用字段10","QueryScheme/query-scheme-1/2315dace-b947-48a7-9f4d-55b9969212d6/placeHolder":"","root-component":"","root-layout":"","query-scheme-container-7dcq":"","Section/query-scheme-container-7dcq/mainTitle":"","Section/query-scheme-container-7dcq/subTitle":"","query-scheme-7dcq":"默认筛选方案","QueryScheme/query-scheme-7dcq/filterText":"筛选","QueryScheme/query-scheme-7dcq/fdc94960-7b76-4afa-9782-01f5339e3ab0":"区域编码","QueryScheme/query-scheme-7dcq/fdc94960-7b76-4afa-9782-01f5339e3ab0/placeHolder":"","QueryScheme/query-scheme-7dcq/5cfce48d-cccf-43a6-be5c-d8a612bf517a":"区域名称","QueryScheme/query-scheme-7dcq/5cfce48d-cccf-43a6-be5c-d8a612bf517a/placeHolder":"","QueryScheme/query-scheme-7dcq/6beb4038-b26f-4981-907e-e30afc99d3e2":"所属厂区","QueryScheme/query-scheme-7dcq/6beb4038-b26f-4981-907e-e30afc99d3e2/placeHolder":"","QueryScheme/query-scheme-7dcq/6beb4038-b26f-4981-907e-e30afc99d3e2/control/help/dialogTitle":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"区域管理表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","button-approve":"提交审批","button-cancel-approve":"取消提交审批","toolBarItem-u3o1":"删除","page-main":"","modalcontainer_1817":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momRegionCode_fdc94960_eus3":"区域编码","momAreaName_5cfce48d_2min":"区域名称","momHead_db1c550e_twie":"负责人","momAssociatedPlant_MomAssociatedPlant_MomPlantName_6beb4038_yanv":"所属厂区","momCreateEdit_CreatedBy_f513a763_00og":"创建人","momCreateEdit_CreatedOn_f513a763_32fs":"创建时间","momCreateEdit_LastChangedBy_f513a763_2d1n":"最后修改人","momCreateEdit_LastChangedOn_f513a763_y9x7":"最后修改时间","modalcontainer_1817_gcjmsymqyglwhform_TextBox/momPlantArea_5e0c2d36_3uao/placeHolder":"","modalcontainer_1817_gcjmsymqyglwhform_TextBox/momHead_3641ac1b_pncn/placeHolder":"","modalcontainer_1817_gcjmsymqyglwhform_momPlantArea_5e0c2d36_3uao":"所属厂区","modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momPlantArea_5e0c2d36_3uao/placeHolder":"","modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momPlantArea_5e0c2d36_3uao/dialogTitle":"","modalcontainer_1817_gcjmsymqyglwhform_root-component":"","modalcontainer_1817_gcjmsymqyglwhform_root-layout":"","modalcontainer_1817_gcjmsymqyglwhform_page-layout":"","modalcontainer_1817_gcjmsymqyglwhform_page-container":"","modalcontainer_1817_gcjmsymqyglwhform_page-header":"","modalcontainer_1817_gcjmsymqyglwhform_header-nav":"","modalcontainer_1817_gcjmsymqyglwhform_header-title-container":"","modalcontainer_1817_gcjmsymqyglwhform_page-header-title":"","modalcontainer_1817_gcjmsymqyglwhform_title":"区域管理维护表单","modalcontainer_1817_gcjmsymqyglwhform_page-header-toolbar":"","modalcontainer_1817_gcjmsymqyglwhform_button-add":"新增","modalcontainer_1817_gcjmsymqyglwhform_button-edit":"编辑","modalcontainer_1817_gcjmsymqyglwhform_basic-form-component-ref":"","modalcontainer_1817_gcjmsymqyglwhform_footer-buttons":"","modalcontainer_1817_gcjmsymqyglwhform_button-approve":"提交","modalcontainer_1817_gcjmsymqyglwhform_button-cancel-approve":"取消提交","modalcontainer_1817_gcjmsymqyglwhform_button-save":"保存","modalcontainer_1817_gcjmsymqyglwhform_button-cancel":"取消","modalcontainer_1817_gcjmsymqyglwhform_basic-form-component":"","modalcontainer_1817_gcjmsymqyglwhform_basic-form-section":"","modalcontainer_1817_gcjmsymqyglwhform_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_1817_gcjmsymqyglwhform_Section/basic-form-section/subTitle":"","modalcontainer_1817_gcjmsymqyglwhform_basic-form-layout":"","modalcontainer_1817_gcjmsymqyglwhform_momRegionCode_f1c345f8_hzwl":"区域编码","modalcontainer_1817_gcjmsymqyglwhform_TextBox/momRegionCode_f1c345f8_hzwl/placeHolder":"","modalcontainer_1817_gcjmsymqyglwhform_momAreaName_eb226c02_1bf8":"区域名称","modalcontainer_1817_gcjmsymqyglwhform_TextBox/momAreaName_eb226c02_1bf8/placeHolder":"","modalcontainer_1817_gcjmsymqyglwhform_momHead_3641ac1b_pncn":"负责人","modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momHead_3641ac1b_pncn/placeHolder":"","modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momHead_3641ac1b_pncn/dialogTitle":"","modalcontainer_1817_gcjmsymqyglwhform_momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw":"所属厂区","modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw/placeHolder":"","modalcontainer_1817_gcjmsymqyglwhform_LookupEdit/momAssociatedPlant_MomAssociatedPlant_MomPlantName_2cd24a5a_5snw/dialogTitle":""}};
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
          const versionKey = "gcjmsymqyglform/" + langCode + ".json";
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
