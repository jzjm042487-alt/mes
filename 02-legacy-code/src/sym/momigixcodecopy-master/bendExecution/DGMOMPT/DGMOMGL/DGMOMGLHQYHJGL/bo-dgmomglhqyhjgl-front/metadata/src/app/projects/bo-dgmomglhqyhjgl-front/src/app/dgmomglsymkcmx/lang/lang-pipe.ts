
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/dgmomglsymkcmx/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/4ea8c166-57f9-4c36-a706-2bd3db2d386a":"主键","QueryScheme/query-scheme-1/4ea8c166-57f9-4c36-a706-2bd3db2d386a/placeHolder":"","QueryScheme/query-scheme-1/3326e4f5-c92a-4e53-857b-a8d97482cae2":"版本","QueryScheme/query-scheme-1/3326e4f5-c92a-4e53-857b-a8d97482cae2/placeHolder":"","QueryScheme/query-scheme-1/cf0d3123-0b5f-4efd-8014-0d668ca63227":"出入库明细id","QueryScheme/query-scheme-1/cf0d3123-0b5f-4efd-8014-0d668ca63227/placeHolder":"","QueryScheme/query-scheme-1/42db7b72-3caf-4ff0-8604-251c562a5d3c":"物料编码","QueryScheme/query-scheme-1/42db7b72-3caf-4ff0-8604-251c562a5d3c/placeHolder":"","QueryScheme/query-scheme-1/794a083c-88a8-4629-a8de-99384ff0afed":"物料名称","QueryScheme/query-scheme-1/794a083c-88a8-4629-a8de-99384ff0afed/placeHolder":"","QueryScheme/query-scheme-1/c40906d5-202f-4e3d-abb2-2c9cd8955f8c":"牌号","QueryScheme/query-scheme-1/c40906d5-202f-4e3d-abb2-2c9cd8955f8c/placeHolder":"","QueryScheme/query-scheme-1/5db77b16-10be-4458-81d8-5f3115785dac":"规格","QueryScheme/query-scheme-1/5db77b16-10be-4458-81d8-5f3115785dac/placeHolder":"","QueryScheme/query-scheme-1/3ab923b6-995b-4c55-a009-35fe461a4559":"是否专用","QueryScheme/query-scheme-1/3ab923b6-995b-4c55-a009-35fe461a4559/placeHolder":"","QueryScheme/query-scheme-1/3ab923b6-995b-4c55-a009-35fe461a4559/control/enumValues/0":"否","QueryScheme/query-scheme-1/3ab923b6-995b-4c55-a009-35fe461a4559/control/enumValues/1":"是","QueryScheme/query-scheme-1/3973eda3-836d-4d9e-ac5a-27e86ce13a53":"单位","QueryScheme/query-scheme-1/3973eda3-836d-4d9e-ac5a-27e86ce13a53/placeHolder":"","QueryScheme/query-scheme-1/86fe2226-69c9-49f1-8aee-24771231bc17":"可用库存","QueryScheme/query-scheme-1/86fe2226-69c9-49f1-8aee-24771231bc17/placeHolder":"","QueryScheme/query-scheme-1/0e12c7a1-278a-48b1-b0ae-760ef584d836":"待出库数量","QueryScheme/query-scheme-1/0e12c7a1-278a-48b1-b0ae-760ef584d836/placeHolder":"","QueryScheme/query-scheme-1/3ad243b1-7518-4a61-9d61-08fa9070e9ca":"实物库存","QueryScheme/query-scheme-1/3ad243b1-7518-4a61-9d61-08fa9070e9ca/placeHolder":"","QueryScheme/query-scheme-1/1119ff7a-636a-42e8-9eca-c6673f8bd2f5":"可领用库存","QueryScheme/query-scheme-1/1119ff7a-636a-42e8-9eca-c6673f8bd2f5/placeHolder":"","QueryScheme/query-scheme-1/592e1a78-728c-484d-9d07-d4c84aa850fa":"备用字段1","QueryScheme/query-scheme-1/592e1a78-728c-484d-9d07-d4c84aa850fa/placeHolder":"","QueryScheme/query-scheme-1/ff8c641d-6e6f-4791-b9e9-8a6112975586":"备用字段2","QueryScheme/query-scheme-1/ff8c641d-6e6f-4791-b9e9-8a6112975586/placeHolder":"","QueryScheme/query-scheme-1/00450918-390c-4952-9bfd-52dbfd2a5778":"备用字段3","QueryScheme/query-scheme-1/00450918-390c-4952-9bfd-52dbfd2a5778/placeHolder":"","QueryScheme/query-scheme-1/6850b1e9-524a-46bc-9e0e-b29fba363927":"备用字段4","QueryScheme/query-scheme-1/6850b1e9-524a-46bc-9e0e-b29fba363927/placeHolder":"","QueryScheme/query-scheme-1/c96993df-849e-4545-9abe-1da4795543f9":"备用字段5","QueryScheme/query-scheme-1/c96993df-849e-4545-9abe-1da4795543f9/placeHolder":"","QueryScheme/query-scheme-1/fec3bf65-093d-4794-a4dc-a1b85bf3f2df":"备用字段6","QueryScheme/query-scheme-1/fec3bf65-093d-4794-a4dc-a1b85bf3f2df/placeHolder":"","QueryScheme/query-scheme-1/f2d1ba28-ac95-4d36-9b53-92f6aa436bb7":"备用字段7","QueryScheme/query-scheme-1/f2d1ba28-ac95-4d36-9b53-92f6aa436bb7/placeHolder":"","QueryScheme/query-scheme-1/a2bf7770-b15a-422c-a33b-7b84d6280219":"备用字段8","QueryScheme/query-scheme-1/a2bf7770-b15a-422c-a33b-7b84d6280219/placeHolder":"","QueryScheme/query-scheme-1/bde7c54d-4e4f-4c31-a180-ae0f6a2d5ca5":"备用字段9","QueryScheme/query-scheme-1/bde7c54d-4e4f-4c31-a180-ae0f6a2d5ca5/placeHolder":"","QueryScheme/query-scheme-1/276eef24-6883-4ed9-9fbc-deac3dff1dd9":"备用字段10","QueryScheme/query-scheme-1/276eef24-6883-4ed9-9fbc-deac3dff1dd9/placeHolder":"","QueryScheme/query-scheme-1/502f7420-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/502f7420-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/502f7420-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/502f7420-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/502f7420-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/502f7420-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/502f7420-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/502f7420-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/4999d4a3-b92d-42d1-9659-753ffdb7434f":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/4999d4a3-b92d-42d1-9659-753ffdb7434f/placeHolder":"","QueryScheme/query-scheme-1/35c166ec-5ccd-481f-a880-f774b429d6e3":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/35c166ec-5ccd-481f-a880-f774b429d6e3/placeHolder":"","QueryScheme/query-scheme-1/35c166ec-5ccd-481f-a880-f774b429d6e3/control/enumValues/true":"true","QueryScheme/query-scheme-1/35c166ec-5ccd-481f-a880-f774b429d6e3/control/enumValues/false":"false","QueryScheme/query-scheme-1/149fb5c3-8929-454f-80c2-183d5c574bc1":"数据所属车间","QueryScheme/query-scheme-1/149fb5c3-8929-454f-80c2-183d5c574bc1/placeHolder":"","QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e":"仓库id","QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e/placeHolder":"","QueryScheme/query-scheme-1/4021c8ef-6631-446c-b8f4-df7c582b47f3":"仓库名称","QueryScheme/query-scheme-1/4021c8ef-6631-446c-b8f4-df7c582b47f3/placeHolder":"","QueryScheme/query-scheme-1/dcf23547-bbcb-48da-80e5-dc1935831c78":"仓库编码","QueryScheme/query-scheme-1/dcf23547-bbcb-48da-80e5-dc1935831c78/placeHolder":"","QueryScheme/query-scheme-1/51271047-abc8-4aef-a1a2-f205fe4a28eb":"仓库负责人","QueryScheme/query-scheme-1/51271047-abc8-4aef-a1a2-f205fe4a28eb/placeHolder":"","QueryScheme/query-scheme-1/d1ca685f-beb2-4c03-85df-989a9fd7182f":"所属工厂","QueryScheme/query-scheme-1/d1ca685f-beb2-4c03-85df-989a9fd7182f/placeHolder":"","QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0":"库区id","QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0/placeHolder":"","QueryScheme/query-scheme-1/375714af-d513-4bee-8d90-b44a4703cbc4":"库区编码","QueryScheme/query-scheme-1/375714af-d513-4bee-8d90-b44a4703cbc4/placeHolder":"","QueryScheme/query-scheme-1/55f73d81-c436-4a41-8c5d-ef3911edc3a7":"库区名称","QueryScheme/query-scheme-1/55f73d81-c436-4a41-8c5d-ef3911edc3a7/placeHolder":"","QueryScheme/query-scheme-1/afa09611-f65e-4e6d-8936-d31b77618cd8":"库区类型","QueryScheme/query-scheme-1/afa09611-f65e-4e6d-8936-d31b77618cd8/placeHolder":"","QueryScheme/query-scheme-1/afa09611-f65e-4e6d-8936-d31b77618cd8/control/enumValues/0":"普通存储","QueryScheme/query-scheme-1/afa09611-f65e-4e6d-8936-d31b77618cd8/control/enumValues/1":"烘焙存储","QueryScheme/query-scheme-1/afa09611-f65e-4e6d-8936-d31b77618cd8/control/enumValues/2":"在制品存储","QueryScheme/query-scheme-1/afa09611-f65e-4e6d-8936-d31b77618cd8/control/enumValues/3":"超期检修存储","QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e":"物料信息id","QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e/placeHolder":"","QueryScheme/query-scheme-1/bab598da-bcc7-493c-9dec-c003f57c0f84":"物料编码","QueryScheme/query-scheme-1/bab598da-bcc7-493c-9dec-c003f57c0f84/placeHolder":"","QueryScheme/query-scheme-1/fdbf8a89-bfa1-4d72-8c4d-4800173759f0":"物料名称","QueryScheme/query-scheme-1/fdbf8a89-bfa1-4d72-8c4d-4800173759f0/placeHolder":"","QueryScheme/query-scheme-1/13417c10-6eaf-452a-9151-6047a2bffe4b":"规格","QueryScheme/query-scheme-1/13417c10-6eaf-452a-9151-6047a2bffe4b/placeHolder":"","QueryScheme/query-scheme-1/4ab52713-6808-437c-9db3-d5812946ba01":"牌号","QueryScheme/query-scheme-1/4ab52713-6808-437c-9db3-d5812946ba01/placeHolder":"","QueryScheme/query-scheme-1/3d9cc75d-2aac-4a0e-ad3d-f1e6f342aec6":"有效期","QueryScheme/query-scheme-1/3d9cc75d-2aac-4a0e-ad3d-f1e6f342aec6/placeHolder":"","QueryScheme/query-scheme-1/00ef83a8-4ed2-48ce-a4cb-c6ce4b37974b":"单位","QueryScheme/query-scheme-1/00ef83a8-4ed2-48ce-a4cb-c6ce4b37974b/placeHolder":"","QueryScheme/query-scheme-1/835eda27-711f-4636-b279-6762d03ffd1a":"数量","QueryScheme/query-scheme-1/835eda27-711f-4636-b279-6762d03ffd1a/placeHolder":"","QueryScheme/query-scheme-1/5b966f8b-061a-4728-a525-ab7555cc0491":"超期时间","QueryScheme/query-scheme-1/5b966f8b-061a-4728-a525-ab7555cc0491/placeHolder":"","QueryScheme/query-scheme-1/d4c11e74-6233-4e47-9239-e8867f52d596":"工号","QueryScheme/query-scheme-1/d4c11e74-6233-4e47-9239-e8867f52d596/placeHolder":"","QueryScheme/query-scheme-1/a35a680e-ab34-4784-9ee5-314ba4226546":"检验编码","QueryScheme/query-scheme-1/a35a680e-ab34-4784-9ee5-314ba4226546/placeHolder":"","QueryScheme/query-scheme-1/13c2af43-4bda-4249-b430-1d2cafb7f778":"发放时间","QueryScheme/query-scheme-1/13c2af43-4bda-4249-b430-1d2cafb7f778/placeHolder":"","QueryScheme/query-scheme-1/f4ce167c-cd05-4e4c-8945-5a718a6df639":"库存上限","QueryScheme/query-scheme-1/f4ce167c-cd05-4e4c-8945-5a718a6df639/placeHolder":"","QueryScheme/query-scheme-1/efb8c012-86c8-40a8-825a-3543821edb87":"库存下限","QueryScheme/query-scheme-1/efb8c012-86c8-40a8-825a-3543821edb87/placeHolder":"","QueryScheme/query-scheme-1/d1ba4ea1-034c-426b-96a9-9cf31d4aa401":"标准烘焙时间","QueryScheme/query-scheme-1/d1ba4ea1-034c-426b-96a9-9cf31d4aa401/placeHolder":"","QueryScheme/query-scheme-1/5b51fff3-c368-4dbc-8bc1-5e42d5324da8":"烘焙时间上限","QueryScheme/query-scheme-1/5b51fff3-c368-4dbc-8bc1-5e42d5324da8/placeHolder":"","QueryScheme/query-scheme-1/c6b804d1-d92d-4ac2-9dfb-ccbc92b1e7bc":"烘焙时间下限","QueryScheme/query-scheme-1/c6b804d1-d92d-4ac2-9dfb-ccbc92b1e7bc/placeHolder":"","QueryScheme/query-scheme-1/6e0efcc0-bb1e-40c9-ae41-bce22f08ac31":"标准烘焙温度","QueryScheme/query-scheme-1/6e0efcc0-bb1e-40c9-ae41-bce22f08ac31/placeHolder":"","QueryScheme/query-scheme-1/69ab9e2e-9af4-4059-941e-a1f92738456f":"烘焙温度上限","QueryScheme/query-scheme-1/69ab9e2e-9af4-4059-941e-a1f92738456f/placeHolder":"","QueryScheme/query-scheme-1/0a390d3f-99ac-4bac-a97c-f356d4460e3b":"烘焙温度下限","QueryScheme/query-scheme-1/0a390d3f-99ac-4bac-a97c-f356d4460e3b/placeHolder":"","QueryScheme/query-scheme-1/7f83ff03-615c-407e-aab7-5abf43ae3a14":"常规最大烘焙次数","QueryScheme/query-scheme-1/7f83ff03-615c-407e-aab7-5abf43ae3a14/placeHolder":"","QueryScheme/query-scheme-1/ad9d37db-092f-4e5a-82d6-6338e3ca841d":"是否核电","QueryScheme/query-scheme-1/ad9d37db-092f-4e5a-82d6-6338e3ca841d/placeHolder":"","QueryScheme/query-scheme-1/ad9d37db-092f-4e5a-82d6-6338e3ca841d/control/enumValues/0":"否","QueryScheme/query-scheme-1/ad9d37db-092f-4e5a-82d6-6338e3ca841d/control/enumValues/1":"是","QueryScheme/query-scheme-1/ef09f201-a028-4504-901f-bb185b50c9c1":"核电最大烘焙次数","QueryScheme/query-scheme-1/ef09f201-a028-4504-901f-bb185b50c9c1/placeHolder":"","QueryScheme/query-scheme-1/ba0b1e90-9140-4a04-8061-77b678152ff0":"出库时长限制","QueryScheme/query-scheme-1/ba0b1e90-9140-4a04-8061-77b678152ff0/placeHolder":"","QueryScheme/query-scheme-1/5c71c820-af1f-4347-8845-498a7dc29ee4":"是否专用","QueryScheme/query-scheme-1/5c71c820-af1f-4347-8845-498a7dc29ee4/placeHolder":"","QueryScheme/query-scheme-1/5c71c820-af1f-4347-8845-498a7dc29ee4/control/enumValues/0":"否","QueryScheme/query-scheme-1/5c71c820-af1f-4347-8845-498a7dc29ee4/control/enumValues/1":"是","QueryScheme/query-scheme-1/8b5b88a3-097c-4876-86df-ff20ca71c498":"货位id","QueryScheme/query-scheme-1/8b5b88a3-097c-4876-86df-ff20ca71c498/placeHolder":"","QueryScheme/query-scheme-1/72fcc8c2-4b7e-413e-927f-6d9b479fad22":"货位","QueryScheme/query-scheme-1/72fcc8c2-4b7e-413e-927f-6d9b479fad22/placeHolder":"","momAvailableStock_86fe2226_c5bx":"可用库存","momMaterialId_MomMaterialId_MomQuantity_835eda27_p53y":"数量","momMaterialId_MomMaterialId_MomInspectionCode_a35a680e_eo4m":"检验编码","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"库存明细列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialId_MomMaterialId_MomMaterialCode_bab598da_s8fy":"物料编码","momMaterialId_MomMaterialId_MomMaterialName_fdbf8a89_kcbw":"物料名称","momInspectionCode_3ff0796e_2ro8":"检验编码","momMaterialId_MomMaterialId_MomSpecifications_13417c10_28h9":"规格","momMaterialId_MomMaterialId_MomMark_4ab52713_aaze":"牌号","momMaterialId_MomMaterialId_MomUnit_00ef83a8_omb1":"单位","momPhysicallnventory_3ad243b1_cl8r":"实物库存","momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_72fcc8c2_fj7b":"货位","momStartBakingTime_dd27dd06_4k2w":"开始烘焙时间","momEndBakingTime_9b9169c5_9xwm":"完成烘焙时间","momBakingCount_3933c652_5irt":"烘焙次数","momPeriodValidity_8dc4efe1_1ija":"有效期"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglsymkcmx/" + langCode + ".json";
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
