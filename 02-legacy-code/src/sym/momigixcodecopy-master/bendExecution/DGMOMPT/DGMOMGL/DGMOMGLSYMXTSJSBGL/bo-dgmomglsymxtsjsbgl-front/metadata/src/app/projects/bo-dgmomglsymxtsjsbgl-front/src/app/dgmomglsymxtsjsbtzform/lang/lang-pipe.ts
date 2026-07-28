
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/dgmomglsymxtsjsbtzform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momWorkshop_57a51ecc_dw4u/enumData/0":"101","GridField/momWorkshop_57a51ecc_dw4u/enumData/1":"102","GridField/momWorkshop_57a51ecc_dw4u/enumData/2":"103","GridField/momWorkshop_57a51ecc_dw4u/enumData/3":"104","GridField/momWorkshop_57a51ecc_dw4u/enumData/4":"106","GridField/momDeviceStatus_0b9dd22a_h0qu/enumData/0":"正常","GridField/momDeviceStatus_0b9dd22a_h0qu/enumData/1":"停机","GridField/momDeviceStatus_0b9dd22a_h0qu/enumData/2":"维修","QueryScheme/query-scheme-1/57a51ecc-554d-4bb4-9216-38ae643b6890/control/enumValues/0":"101","QueryScheme/query-scheme-1/57a51ecc-554d-4bb4-9216-38ae643b6890/control/enumValues/1":"102","QueryScheme/query-scheme-1/57a51ecc-554d-4bb4-9216-38ae643b6890/control/enumValues/2":"103","QueryScheme/query-scheme-1/57a51ecc-554d-4bb4-9216-38ae643b6890/control/enumValues/3":"104","QueryScheme/query-scheme-1/57a51ecc-554d-4bb4-9216-38ae643b6890/control/enumValues/4":"106","QueryScheme/query-scheme-1/0b9dd22a-f587-4be5-9d80-b55e25ffdb8d/control/enumValues/0":"正常","QueryScheme/query-scheme-1/0b9dd22a-f587-4be5-9d80-b55e25ffdb8d/control/enumValues/1":"停机","QueryScheme/query-scheme-1/0b9dd22a-f587-4be5-9d80-b55e25ffdb8d/control/enumValues/2":"维修","momWorkshop_57a51ecc_dw4u":"所属车间","momOrgMy_MomOrgMy_name_eea19b15_2pce":"所属车间","button-approve":"提交审批","button-cancel-approve":"取消提交审批","button-view":"查看","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/e9718472-3560-4962-814d-f38b316861f4":"主键","QueryScheme/query-scheme-1/e9718472-3560-4962-814d-f38b316861f4/placeHolder":"","QueryScheme/query-scheme-1/90f612fe-b689-4ee5-b2ba-c3b6ff59dd95":"版本","QueryScheme/query-scheme-1/90f612fe-b689-4ee5-b2ba-c3b6ff59dd95/placeHolder":"","QueryScheme/query-scheme-1/16d0cb38-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/16d0cb38-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/16d0cb38-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/16d0cb38-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/16d0cb38-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/16d0cb38-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/35cb69d8-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/35cb69d8-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/e9dd8816-b054-4c57-a2ed-a5646bdc8197":"设备编号","QueryScheme/query-scheme-1/e9dd8816-b054-4c57-a2ed-a5646bdc8197/placeHolder":"","QueryScheme/query-scheme-1/eced41e6-bdc9-44e7-a44d-0dd6951cf2ff":"设备名称","QueryScheme/query-scheme-1/eced41e6-bdc9-44e7-a44d-0dd6951cf2ff/placeHolder":"","QueryScheme/query-scheme-1/04e364ae-31a7-411c-8358-0b2dbdb66b41":"规格型号","QueryScheme/query-scheme-1/04e364ae-31a7-411c-8358-0b2dbdb66b41/placeHolder":"","QueryScheme/query-scheme-1/99da5aba-4780-4a69-b59a-472cb4060678":"类型编号","QueryScheme/query-scheme-1/99da5aba-4780-4a69-b59a-472cb4060678/placeHolder":"","QueryScheme/query-scheme-1/960c5551-7ccb-4a0e-9f40-d1d63c3c19f0":"类型名称","QueryScheme/query-scheme-1/960c5551-7ccb-4a0e-9f40-d1d63c3c19f0/placeHolder":"","QueryScheme/query-scheme-1/dc66236a-8ccf-438d-afda-71ff96f1e9ef":"设备主次","QueryScheme/query-scheme-1/dc66236a-8ccf-438d-afda-71ff96f1e9ef/placeHolder":"","QueryScheme/query-scheme-1/865523f8-8337-4616-8c3a-11bd4aaa1f2f":"功能位置","QueryScheme/query-scheme-1/865523f8-8337-4616-8c3a-11bd4aaa1f2f/placeHolder":"","QueryScheme/query-scheme-1/2cae9c74-a580-4798-9e8f-3d34a86eae2e":"安装地点","QueryScheme/query-scheme-1/2cae9c74-a580-4798-9e8f-3d34a86eae2e/placeHolder":"","QueryScheme/query-scheme-1/57a51ecc-554d-4bb4-9216-38ae643b6890":"所属车间","QueryScheme/query-scheme-1/57a51ecc-554d-4bb4-9216-38ae643b6890/placeHolder":"","QueryScheme/query-scheme-1/cb0d6087-6f81-470b-b04d-e3b40e0b7eca":"分管部门","QueryScheme/query-scheme-1/cb0d6087-6f81-470b-b04d-e3b40e0b7eca/placeHolder":"","QueryScheme/query-scheme-1/8e851943-7af9-4521-8009-9f07fa0f40c3":"供货商","QueryScheme/query-scheme-1/8e851943-7af9-4521-8009-9f07fa0f40c3/placeHolder":"","QueryScheme/query-scheme-1/4062f02c-b48b-479f-aff9-b7d3c8d28bb0":"生产日期","QueryScheme/query-scheme-1/4062f02c-b48b-479f-aff9-b7d3c8d28bb0/placeHolder":"","QueryScheme/query-scheme-1/0b9dd22a-f587-4be5-9d80-b55e25ffdb8d":"设备状态","QueryScheme/query-scheme-1/0b9dd22a-f587-4be5-9d80-b55e25ffdb8d/placeHolder":"","QueryScheme/query-scheme-1/ff44b203-dd5d-4cce-a864-6246faf6b349":"备用字段1","QueryScheme/query-scheme-1/ff44b203-dd5d-4cce-a864-6246faf6b349/placeHolder":"","QueryScheme/query-scheme-1/db09d41d-245f-4acd-bc8a-7a4a40374a8a":"备用字段2","QueryScheme/query-scheme-1/db09d41d-245f-4acd-bc8a-7a4a40374a8a/placeHolder":"","QueryScheme/query-scheme-1/1adcbedf-887a-4b51-b1a5-3f66ef80801d":"备用字段3","QueryScheme/query-scheme-1/1adcbedf-887a-4b51-b1a5-3f66ef80801d/placeHolder":"","QueryScheme/query-scheme-1/ce092c2b-c4be-4256-b740-33c848a2fe8f":"备用字段4","QueryScheme/query-scheme-1/ce092c2b-c4be-4256-b740-33c848a2fe8f/placeHolder":"","QueryScheme/query-scheme-1/1ee14169-cda9-429c-a7aa-25fe2f5a89b0":"备用字段5","QueryScheme/query-scheme-1/1ee14169-cda9-429c-a7aa-25fe2f5a89b0/placeHolder":"","QueryScheme/query-scheme-1/ed367a54-7b62-4751-a90c-59142e7fa845":"备用字段6","QueryScheme/query-scheme-1/ed367a54-7b62-4751-a90c-59142e7fa845/placeHolder":"","QueryScheme/query-scheme-1/352add7c-5005-40e2-a467-bff0927aa74c":"备用字段7","QueryScheme/query-scheme-1/352add7c-5005-40e2-a467-bff0927aa74c/placeHolder":"","QueryScheme/query-scheme-1/24a92b50-0ded-47fd-aa7c-d28d7a437af8":"备用字段8","QueryScheme/query-scheme-1/24a92b50-0ded-47fd-aa7c-d28d7a437af8/placeHolder":"","QueryScheme/query-scheme-1/8fb48063-21df-441b-991b-2c3081568635":"备用字段9","QueryScheme/query-scheme-1/8fb48063-21df-441b-991b-2c3081568635/placeHolder":"","QueryScheme/query-scheme-1/315bcfad-ba35-4060-8988-8ca02063e2cb":"备用字段10","QueryScheme/query-scheme-1/315bcfad-ba35-4060-8988-8ca02063e2cb/placeHolder":"","QueryScheme/query-scheme-1/21923d17-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/21923d17-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/21923d17-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/21923d17-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/21923d17-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/21923d17-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/21923d17-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/21923d17-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/b412b741-ac69-4497-837d-805ed6bbf95a":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/b412b741-ac69-4497-837d-805ed6bbf95a/placeHolder":"","QueryScheme/query-scheme-1/ed6ed642-3426-4f8d-a544-7faf773f4b72":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/ed6ed642-3426-4f8d-a544-7faf773f4b72/placeHolder":"","toolBarItem-zks8":"筛选条件测试","root-component":"","root-layout":"","query-scheme-container-2xnt":"","Section/query-scheme-container-2xnt/mainTitle":"","Section/query-scheme-container-2xnt/subTitle":"","query-scheme-2xnt":"默认筛选方案","QueryScheme/query-scheme-2xnt/filterText":"筛选","QueryScheme/query-scheme-2xnt/6ae9c64e-36a6-461d-86fc-eaeca2689aa9":"所属车间","QueryScheme/query-scheme-2xnt/6ae9c64e-36a6-461d-86fc-eaeca2689aa9/placeHolder":"","QueryScheme/query-scheme-2xnt/6ae9c64e-36a6-461d-86fc-eaeca2689aa9/control/help/dialogTitle":"","QueryScheme/query-scheme-2xnt/dc66236a-8ccf-438d-afda-71ff96f1e9ef":"设备主次","QueryScheme/query-scheme-2xnt/dc66236a-8ccf-438d-afda-71ff96f1e9ef/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"设备台账","page-header-toolbar":"","button-add":"新增","button-edit":"修改","button-delete":"删除","toolBarItem-x9j2":"启用","toolBarItem-qiom":"停用","page-main":"","data-grid-component-ref":"","modalcontainer_0376":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momWorkshop_MomWorkshop_MomFactoryName_6ae9c64e_up3a":"所属车间","momproductionine_Momproductionine_MomLineName_4d9adb5e_8fj4":"所属产线","momEquipmentNumber_e9dd8816_qzda":"设备编号","momEquipmentName_eced41e6_d1zy":"设备名称","momSpecificationModel_04e364ae_40nh":"规格型号","momTypeNumber_99da5aba_soqo":"类型编号","momTypeName_960c5551_kel5":"类型名称","momEquipmentPrimarySecondary_dc66236a_icic":"设备主次","momFunctionLocation_865523f8_ue3c":"功能位置","momInstallationLocation_2cae9c74_8nry":"安装地点","momDepartmentCharge_cb0d6087_vna3":"分管部门","momSupplier_8e851943_chkv":"供货商","momDateManufacture_4062f02c_u5f9":"生产日期","momDeviceStatus_0b9dd22a_h0qu":"设备状态","momEnableStatus_f289bc21_rx6j":"启用状态","GridField/momEnableStatus_f289bc21_rx6j/enumData/0":"启用","GridField/momEnableStatus_f289bc21_rx6j/enumData/1":"禁用","processingArea_d209abab_v54w":"加工区域","GridField/processingArea_d209abab_v54w/enumData/0":"精加工","GridField/processingArea_d209abab_v54w/enumData/1":"粗加工"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglsymxtsjsbtzform/" + langCode + ".json";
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
