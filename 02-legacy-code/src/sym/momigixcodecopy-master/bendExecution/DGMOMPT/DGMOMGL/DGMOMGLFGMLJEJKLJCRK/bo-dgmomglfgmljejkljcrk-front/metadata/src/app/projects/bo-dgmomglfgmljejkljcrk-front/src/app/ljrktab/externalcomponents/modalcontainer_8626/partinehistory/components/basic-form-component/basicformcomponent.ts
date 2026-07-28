
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer8626partinehistoryBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer8626partinehistoryDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer8626partinehistoryLangService } from '../../lang/lang-pipe';

import { Modalcontainer8626partinehistoryBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer8626partinehistoryBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PartInehistory-lcgs-component_partinehistory_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer8626partinehistoryDGMOMLJCRKSYMRepository },
        Modalcontainer8626partinehistoryLangService,
        { provide: NAMESPACE, useValue: 'PartInehistory-lcgs-component_partinehistory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer8626partinehistoryBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer8626partinehistoryBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer8626partinehistoryBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer8626partinehistoryBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer8626partinehistoryBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer8626partinehistoryLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_8626_partinehistory_Section/basic-form-section/mainTitle", this.lang, "");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_8626_partinehistory_Section/basic-form-section/subTitle", this.lang, "");
    momDocumentTime_8aa5f7af_vyiq_PlaceHolder = this.langService.transform("modalcontainer_8626_partinehistory_DateBox/momDocumentTime_8aa5f7af_vyiq/placeHolder", this.lang, "");
    momDocumentType_f77673b0_a3a0EnumData = [
        {
            "name": this.langService.transform("modalcontainer_8626_partinehistory_EnumField/momDocumentType_f77673b0_a3a0/enumData/0", this.lang, "正常入库"),
            "value": "0"
        },
        {
            "name": this.langService.transform("modalcontainer_8626_partinehistory_EnumField/momDocumentType_f77673b0_a3a0/enumData/2", this.lang, "正常出库"),
            "value": "2"
        },
        {
            "name": this.langService.transform("modalcontainer_8626_partinehistory_EnumField/momDocumentType_f77673b0_a3a0/enumData/3", this.lang, "退库"),
            "value": "3"
        },
        {
            "name": this.langService.transform("modalcontainer_8626_partinehistory_EnumField/momDocumentType_f77673b0_a3a0/enumData/4", this.lang, "报损入库"),
            "value": "4"
        },
        {
            "name": this.langService.transform("modalcontainer_8626_partinehistory_EnumField/momDocumentType_f77673b0_a3a0/enumData/5", this.lang, "报溢入库"),
            "value": "5"
        }
    ];
    momDocumentType_f77673b0_a3a0_PlaceHolder = this.langService.transform("modalcontainer_8626_partinehistory_EnumField/momDocumentType_f77673b0_a3a0/placeHolder", this.lang, "");
    momCode_052c1f61_qx39_PlaceHolder = this.langService.transform("modalcontainer_8626_partinehistory_TextBox/momCode_052c1f61_qx39/placeHolder", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_0923f460_64c7_PlaceHolder = this.langService.transform("modalcontainer_8626_partinehistory_TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_0923f460_64c7/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momJobNumber_3fd09d59_qia0_PlaceHolder = this.langService.transform("modalcontainer_8626_partinehistory_TextBox/momProductionPlan_MomProductionPlan_momJobNumber_3fd09d59_qia0/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b066c7dc_g1tw_PlaceHolder = this.langService.transform("modalcontainer_8626_partinehistory_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_b066c7dc_g1tw/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingName_ea8dc5ea_l4ei_PlaceHolder = this.langService.transform("modalcontainer_8626_partinehistory_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_ea8dc5ea_l4ei/placeHolder", this.lang, "");
}