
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

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer4239dgmomglsymbzglwhformBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLRepository } from '../../models/dgmomglhqybzglrepository';
import { Modalcontainer4239dgmomglsymbzglwhformLangService } from '../../lang/lang-pipe';

import { Modalcontainer4239dgmomglsymbzglwhformBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer4239dgmomglsymbzglwhformBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer4239dgmomglsymbzglwhformbasicformviewmodelmomAffFactoryBeforeHelp1Handler } from '../../viewmodels/handlers/basicformviewmodelmomafffactorybeforehelp1handler';
import { Modalcontainer4239dgmomglsymbzglwhformmomAffFactoryClearHandler } from '../../viewmodels/handlers/momafffactoryclearhandler';
import { Modalcontainer4239dgmomglsymbzglwhformbasicformviewmodelmomProductionLineMomProductionLineMomLineNameLookupPicking1Handler } from '../../viewmodels/handlers/basicformviewmodelmomproductionlinemomproductionlinemomlinenamelookuppicking1handler';
import { DGMOMGLSYMBZGLWHFormFrmControllerService as DGMOMGLSYMBZGLWHFormFrmControllerService1 } from '../../services/dgmomglsymbzglwhform_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLSYMBZGLWHForm-cop7-component_dgmomglsymbzglwhform_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer4239dgmomglsymbzglwhformDGMOMGLHQYBZGLRepository },
        Modalcontainer4239dgmomglsymbzglwhformLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLSYMBZGLWHForm-cop7-component_dgmomglsymbzglwhform' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer4239dgmomglsymbzglwhformBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer4239dgmomglsymbzglwhformBasicFormViewmodelUIState },
        DGMOMGLSYMBZGLWHFormFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer4239dgmomglsymbzglwhformBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4239dgmomglsymbzglwhformbasicformviewmodelmomAffFactoryBeforeHelp1Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4239dgmomglsymbzglwhformmomAffFactoryClearHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer4239dgmomglsymbzglwhformbasicformviewmodelmomProductionLineMomProductionLineMomLineNameLookupPicking1Handler, multi: true },
        ]
})
export class Modalcontainer4239dgmomglsymbzglwhformBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr')
    momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr: LookupGridComponent;
            
    @ViewChild('momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu')
    momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu: LookupGridComponent;
            
    @ViewChild('momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv')
    momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer4239dgmomglsymbzglwhformBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer4239dgmomglsymbzglwhformLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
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
        this.componentManagerService.appendControl('momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr', this.momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr);
        this.componentManagerService.appendControl('momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu', this.momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu);
        this.componentManagerService.appendControl('momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv', this.momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv);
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
    momAssociatedFactoryMomMomAssociatedFactoryMomFactoryNameB4d8532cE4qrLookupPicked = (data) => {
        return this.viewModel.basicformviewmodelmomAffFactoryBeforeHelp1.call(this, data);
    }; 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_Section/basic-form-section/mainTitle", this.lang, "填报信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomAssociatedFactoryMomMomAssociatedFactoryMomFactoryNameb4d8532ce4qrDialogTitle = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_LookupEdit/momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr/dialogTitle", this.lang, "");
    momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr_PlaceHolder = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_LookupEdit/momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qr/placeHolder", this.lang, "");
    momAssociatedFactory_MomMomAssociatedFactory_MomFactoryName_b4d8532c_e4qrQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomAssociatedWorkCenterMomAssociatedWorkCenterMomWorkCenterNamede91afdf51cuDialogTitle = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_LookupEdit/momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu/dialogTitle", this.lang, "");
    momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu_PlaceHolder = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_LookupEdit/momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cu/placeHolder", this.lang, "");
    momAssociatedWorkCenter_MomAssociatedWorkCenter_MomWorkCenterName_de91afdf_51cuQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomProductionLineMomProductionLineMomLineName99c9b3b90xkvDialogTitle = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_LookupEdit/momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv/dialogTitle", this.lang, "");
    momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv_PlaceHolder = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_LookupEdit/momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkv/placeHolder", this.lang, "");
    momProductionLine_MomProductionLine_MomLineName_99c9b3b9_0xkvQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    workshopCode_fd62e8f9_1ulqEnumData = [
        {
            "name": this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_EnumField/workshopCode_fd62e8f9_1ulq/enumData/0", this.lang, "A102"),
            "value": "0",
            "disabled": false
        },
        {
            "name": this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_EnumField/workshopCode_fd62e8f9_1ulq/enumData/1", this.lang, "A102_2"),
            "value": "1",
            "disabled": false
        }
    ];
    workshopCode_fd62e8f9_1ulq_PlaceHolder = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_EnumField/workshopCode_fd62e8f9_1ulq/placeHolder", this.lang, "");
    momTeamCode_85d0ccf4_aqf2_PlaceHolder = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_TextBox/momTeamCode_85d0ccf4_aqf2/placeHolder", this.lang, "");
    momTeamName_480aa200_a2jj_PlaceHolder = this.langService.transform("modalcontainer_4239_dgmomglsymbzglwhform_TextBox/momTeamName_480aa200_a2jj/placeHolder", this.lang, "");
}