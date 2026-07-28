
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

import { Modalcontainer0695partreturnhistoryBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMRepository } from '../../models/dgmomljcrksymrepository';
import { Modalcontainer0695partreturnhistoryLangService } from '../../lang/lang-pipe';

import { Modalcontainer0695partreturnhistoryBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer0695partreturnhistoryBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'PartReturnhistory-2f7h-component_partreturnhistory_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer0695partreturnhistoryDGMOMLJCRKSYMRepository },
        Modalcontainer0695partreturnhistoryLangService,
        { provide: NAMESPACE, useValue: 'PartReturnhistory-2f7h-component_partreturnhistory' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer0695partreturnhistoryBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer0695partreturnhistoryBasicFormViewmodelUIState },
        { provide: ViewModel, useClass: Modalcontainer0695partreturnhistoryBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        ]
})
export class Modalcontainer0695partreturnhistoryBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer0695partreturnhistoryBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer0695partreturnhistoryLangService,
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_0695_partreturnhistory_Section/basic-form-section/mainTitle", this.lang, "");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_0695_partreturnhistory_Section/basic-form-section/subTitle", this.lang, "");
    momDocumentTime_fb0a75f4_hv2s_PlaceHolder = this.langService.transform("modalcontainer_0695_partreturnhistory_DateBox/momDocumentTime_fb0a75f4_hv2s/placeHolder", this.lang, "");
    momDocumentType_47104feb_5u47EnumData = [
        {
            "name": this.langService.transform("modalcontainer_0695_partreturnhistory_EnumField/momDocumentType_47104feb_5u47/enumData/3", this.lang, "退库"),
            "value": "3"
        }
    ];
    momDocumentType_47104feb_5u47_PlaceHolder = this.langService.transform("modalcontainer_0695_partreturnhistory_EnumField/momDocumentType_47104feb_5u47/placeHolder", this.lang, "");
    momReturnNumber_f6d94b0d_qhd1_PlaceHolder = this.langService.transform("modalcontainer_0695_partreturnhistory_TextBox/momReturnNumber_f6d94b0d_qhd1/placeHolder", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_4b809263_nmfm_PlaceHolder = this.langService.transform("modalcontainer_0695_partreturnhistory_TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_4b809263_nmfm/placeHolder", this.lang, "");
    momHandledBy_MomHandledBy_Name_f0d980f4_wnj1_PlaceHolder = this.langService.transform("modalcontainer_0695_partreturnhistory_TextBox/momHandledBy_MomHandledBy_Name_f0d980f4_wnj1/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momJobNumber_3db262b4_dhvf_PlaceHolder = this.langService.transform("modalcontainer_0695_partreturnhistory_TextBox/momProductionPlan_MomProductionPlan_momJobNumber_3db262b4_dhvf/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingNumber_c0d93620_izxx_PlaceHolder = this.langService.transform("modalcontainer_0695_partreturnhistory_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_c0d93620_izxx/placeHolder", this.lang, "");
    momProductionPlan_MomProductionPlan_momPartsDrawingName_945103c4_1veu_PlaceHolder = this.langService.transform("modalcontainer_0695_partreturnhistory_TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_945103c4_1veu/placeHolder", this.lang, "");
}